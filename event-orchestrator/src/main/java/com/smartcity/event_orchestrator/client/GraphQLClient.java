package com.smartcity.event_orchestrator.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartcity.publicservice.generated.types.PublicService;
import com.smartcity.publicservice.generated.types.PublicServiceInput;
import com.smartcity.publicservice.generated.types.ServiceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class GraphQLClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${services.public-service.graphql-url}")
    private String GRAPHQL_URL;

    /**
     * Creates an event using generated GraphQL types
     */
    public PublicService createEventService(String eventName, String description,
            String location, String zone,
            String startTime, String endTime) {
        try {
            // Build input using generated type
            PublicServiceInput input = PublicServiceInput.newBuilder()
                    .name(eventName)
                    .type(ServiceType.OTHER)
                    .description(description)
                    .address(location)
                    .zone(zone)
                    .openingHours(startTime + " à " + endTime)
                    .contactEmail("contact@event.com")
                    .contactPhone("0123456789")
                    .build();

            // Build GraphQL mutation
            String mutation = """
                    mutation($input: PublicServiceInput!) {
                        addPublicService(input: $input) {
                            id
                            name
                            type
                            address
                            zone
                            isOpenNow
                        }
                    }
                    """;

            // Create request body with variables
            String requestBody = String.format(
                    "{\"query\":\"%s\",\"variables\":{\"input\":%s}}",
                    mutation.replace("\n", "\\n").replace("\"", "\\\""),
                    objectMapper.writeValueAsString(input));

            log.info("GraphQL Request: {}", requestBody);

            // Send request
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    GRAPHQL_URL,
                    HttpMethod.POST,
                    entity,
                    String.class);

            log.info("GraphQL Response: {}", response.getBody());

            // Parse response to generated type
            JsonNode root = objectMapper.readTree(response.getBody());
            JsonNode data = root.path("data").path("addPublicService");

            return objectMapper.treeToValue(data, PublicService.class);

        } catch (Exception e) {
            log.error("GraphQL Error", e);
            return null;
        }
    }
}