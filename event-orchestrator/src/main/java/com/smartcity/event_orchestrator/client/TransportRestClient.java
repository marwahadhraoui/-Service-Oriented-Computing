package com.smartcity.event_orchestrator.client;

import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class TransportRestClient {
private final RestTemplate restTemplate;
private final ObjectMapper objectMapper;

@Value("${services.mobility.url:http://localhost:8080}")
private String mobilityBaseUrl;

public TransportRestClient(RestTemplate restTemplate) {
    this.restTemplate = new RestTemplate();
    this.objectMapper = new ObjectMapper();
}

/**
 * Récupère les lignes de transport disponibles pour une zone
 */
public List<TransportLine> getTransportLines(String zone) {
    log.info(" Appel REST pour les transports en zone: {}", zone);

    try {
        String url = mobilityBaseUrl + "/api/mobility/lines";

        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return parseTransportLines(response.getBody());
        } else {
            log.warn("REST API returned non-2xx status: {}", response.getStatusCode());
            return getMockTransportLines(zone);
        }

    } catch (Exception e) {
        log.error("Erreur lors de l'appel REST", e);
        return getMockTransportLines(zone);
    }
}

/**
 * Récupère le statut du trafic
 */
public String getTrafficStatus(String zone) {
    try {
        String url = mobilityBaseUrl + "/api/mobility/traffic-status";

        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return response.getBody();
        }

    } catch (Exception e) {
        log.error("Erreur lors de la récupération du statut du trafic", e);
    }

    return "{\"status\": \"NORMAL\", \"message\": \"Trafic fluide\"}";
}

/**
 * Vérifie les horaires pour une ligne spécifique
 */
public List<Schedule> getSchedules(String lineNumber) {
    try {
        String url = mobilityBaseUrl + "/api/mobility/schedules/" + lineNumber;

        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return parseSchedules(response.getBody());
        }

    } catch (Exception e) {
        log.error("Erreur lors de la récupération des horaires", e);
    }

    return new ArrayList<>();
}

/**
 * Parse la réponse JSON des lignes de transport
 */
private List<TransportLine> parseTransportLines(String jsonResponse) {
    List<TransportLine> lines = new ArrayList<>();

    try {
        JsonNode root = objectMapper.readTree(jsonResponse);

        if (root.isArray()) {
            for (JsonNode node : root) {
                TransportLine line = new TransportLine();
                line.setLineNumber(node.path("lineNumber").asText());
                line.setTransportType(node.path("transportType").asText());
                line.setStatus(node.path("status").asText());
                lines.add(line);
            }
        }

        log.info("✅ {} lignes de transport trouvées", lines.size());

    } catch (Exception e) {
        log.warn("Impossible de parser la réponse JSON, utilisation des données mockées", e);
        lines = getMockTransportLines("default");
    }

    return lines;
}

/**
 * Parse les horaires
 */
private List<Schedule> parseSchedules(String jsonResponse) {
    List<Schedule> schedules = new ArrayList<>();

    try {
        JsonNode root = objectMapper.readTree(jsonResponse);

        if (root.isArray()) {
            for (JsonNode node : root) {
                Schedule schedule = new Schedule();
                schedule.setLineNumber(node.path("lineNumber").asText());
                schedule.setDeparture(node.path("departure").asText());
                schedule.setArrival(node.path("arrival").asText());
                schedule.setStatus(node.path("status").asText());
                schedules.add(schedule);
            }
        }

    } catch (Exception e) {
        log.warn("Impossible de parser les horaires", e);
    }

    return schedules;
}

/**
 * Données mockées pour les tests
 */
private List<TransportLine> getMockTransportLines(String zone) {
    List<TransportLine> lines = new ArrayList<>();

    switch (zone.toUpperCase()) {
        case "CENTRE VILLE":
            lines.add(new TransportLine("L1", "BUS", "ACTIVE"));
            lines.add(new TransportLine("L2", "METRO", "ACTIVE"));
            lines.add(new TransportLine("L3", "BUS", "DELAYED"));
            break;
        case "NORD":
            lines.add(new TransportLine("L4", "BUS", "ACTIVE"));
            lines.add(new TransportLine("L5", "TRAM", "ACTIVE"));
            break;
        case "SUD":
            lines.add(new TransportLine("L6", "BUS", "ACTIVE"));
            lines.add(new TransportLine("L7", "METRO", "ACTIVE"));
            lines.add(new TransportLine("L8", "BUS", "ACTIVE"));
            break;
        default:
            lines.add(new TransportLine("L1", "BUS", "ACTIVE"));
            lines.add(new TransportLine("L2", "METRO", "ACTIVE"));
    }

    return lines;
}

@lombok.Data
@lombok.NoArgsConstructor
@lombok.AllArgsConstructor
public static class TransportLine {
    private String lineNumber;
    private String transportType;
    private String status;
}

@lombok.Data
@lombok.NoArgsConstructor
@lombok.AllArgsConstructor
public static class Schedule {
    private String lineNumber;
    private String departure;
    private String arrival;
    private String status;
}
}