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
        String url = mobilityBaseUrl + "/api/mobility/lines";
        log.info("Appel REST vers le service Mobilité: {}", url);

        try {
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            log.info("Réponse Mobilité (Status: {}): {}", response.getStatusCode(), response.getBody());

            if (response.getStatusCode().is2xxSuccessful()) {
                return parseTransportLines(response.getBody());
            } else {
                log.warn("Erreur API Mobilité: {}", response.getStatusCode());
                return new ArrayList<>();
            }

        } catch (Exception e) {
            log.error("EXCEPTION lors de l'appel Mobilité vers {}", url, e);
            return new ArrayList<>();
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
                    line.setLineNumber(node.path("lineNumber").asText("N/A"));
                    line.setTransportType(node.path("type").asText(node.path("transportType").asText("Unknown")));
                    line.setStatus(node.path("status").asText("Unknown"));
                    lines.add(line);
                }
            }

            log.info("✅ {} lignes de transport trouvées", lines.size());

        } catch (Exception e) {
            log.error("Erreur de parsing JSON Mobilité", e);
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