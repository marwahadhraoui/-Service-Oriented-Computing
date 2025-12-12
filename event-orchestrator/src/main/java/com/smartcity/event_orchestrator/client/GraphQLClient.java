package com.smartcity.event_orchestrator.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class GraphQLClient {

    private final RestTemplate restTemplate = new RestTemplate();

    // endpoint GraphQL
    private final String GRAPHQL_URL = "http://localhost:8085/graphql";

    /**
     * Crée un évenement
     */
    public String createEventService(String eventName, String description,
                                     String location, String zone,
                                     String startTime, String endTime) {

        try {
            // Construction de la mutation GraphQL
            String mutation = String.format("""
                mutation {
                    addPublicService(input: {
                        name: "%s",
                        type: OTHER,
                        description: "%s",
                        address: "%s",
                        zone: "%s",
                        openingHours: "%s à %s",
                        contactEmail: "contact@event.com",
                        contactPhone: "0123456789"
                    }) {
                        id
                        name
                        type
                        address
                        zone
                    }
                }
                """,
                    eventName,
                    description,
                    location,
                    zone,
                    startTime,
                    endTime
            );

            // Formater la requête GraphQL
            String requestBody = String.format("{\"query\":\"%s\"}",
                    mutation.replace("\n", "\\n").replace("\"", "\\\""));

            // Headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Envoi de la requête
            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    GRAPHQL_URL,
                    HttpMethod.POST,
                    entity,
                    String.class
            );
            return response.getBody();

        } catch (Exception e) {
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }

    /**
     * Récupère un service par ID
     */
    public String getServiceById(String serviceId) {
        try {
            String query = String.format("""
                query {
                    publicService(id: "%s") {
                        id
                        name
                        type
                        address
                        zone
                        isOpenNow
                    }
                }
                """, serviceId);

            String requestBody = String.format("{\"query\":\"%s\"}",
                    query.replace("\n", "\\n").replace("\"", "\\\""));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    GRAPHQL_URL,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            return response.getBody();

        } catch (Exception e) {
            log.error("Erreur lors de la récupération du service", e);
            return null;
        }
    }
}