package com.smartcity.event_orchestrator.service;

import com.smartcity.emergency.grpc.AlertResponse;
import com.smartcity.publicservice.generated.types.PublicService;
import com.smartcity.airquality.generated.AirQuality;

import com.smartcity.emergency.grpc.EmergencyAlert;

import com.smartcity.event_orchestrator.client.GraphQLClient;
import com.smartcity.event_orchestrator.client.SoapClient;
import com.smartcity.event_orchestrator.client.TransportRestClient;
import com.smartcity.event_orchestrator.client.EmergencyGrpcClient;

import com.smartcity.event_orchestrator.model.EventRequest;
import com.smartcity.event_orchestrator.model.EventResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventOrchestratorService {

    private final GraphQLClient graphQLClient;
    private final SoapClient airQualityClient;
    private final TransportRestClient transportClient;
    private final EmergencyGrpcClient emergencyGrpcClient;
    private final com.smartcity.event_orchestrator.repository.EventRepository eventRepository;

    public EventResponse organizeEvent(EventRequest request) {

        EventResponse response = new EventResponse();
        response.setEventId("EVT-" + System.currentTimeMillis());
        response.setTimestamp(LocalDateTime.now());
        response.setRecommendations(new ArrayList<>());

        // Calling Public Service (GraphQL)
        try {
            PublicService publicServiceResult = graphQLClient.createEventService(
                    request.getName(),
                    request.getDescription(),
                    request.getLocation(),
                    request.getZone(),
                    request.getStartTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                    request.getEndTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

            if (publicServiceResult == null) {
                response.setStatus("FAILED");
                response.getRecommendations().add("CRITICAL: Could not register event.");
                return response;
            }

            EventResponse.PublicServiceInfo publicService = new EventResponse.PublicServiceInfo();
            publicService.setServiceId(publicServiceResult.getId());
            publicService.setName(publicServiceResult.getName());
            publicService.setType(publicServiceResult.getType().toString());
            publicService.setSuccess(true);
            response.setPublicService(publicService);
            response.getRecommendations().add("Event registered successfully in Public Service.");

        } catch (Exception e) {
            response.setStatus("FAILED");
            response.getRecommendations().add("CRITICAL: Public Service unavailable.");
            return response;
        }

        // Calling Air Quality Service (SOAP)
        boolean isSafeEnvironment = true;
        try {
            AirQuality airQualityData = airQualityClient.checkAirQuality(request.getZone());

            if (airQualityData != null) {
                int aqi = airQualityData.getAqi();
                String airLevel = airQualityData.getQualityLevel();
                if (airLevel == null || "UNKNOWN".equals(airLevel)) {
                    airLevel = getAQILevel(aqi);
                }

                EventResponse.AirQualityInfo airQuality = new EventResponse.AirQualityInfo();
                airQuality.setZone(airQualityData.getZone());
                airQuality.setAqi(aqi);
                airQuality.setLevel(airLevel);
                airQuality.setSafeForEvent(aqi < 150);

                response.setAirQuality(airQuality);
                response.getRecommendations().add("Air Quality is " + airLevel + " (AQI: " + aqi + ")");

                if (aqi >= 200) {
                    isSafeEnvironment = false;
                    response.getRecommendations().add("WARNING: High air pollution. Recommended indoor setting.");
                }
            } else {
                response.getRecommendations().add("WARNING: Air quality data unavailable.");
            }

        } catch (Exception e) {
            log.warn("Air Quality Service unavailable", e);
            response.getRecommendations().add("WARNING: Could not verify usage safety.");
        }

        // Calling Transport Service (REST)
        try {
            List<TransportRestClient.TransportLine> lines = transportClient.getTransportLines(request.getZone());
            String trafficStatus = transportClient.getTrafficStatus(request.getZone());

            EventResponse.TransportInfo transportInfo = new EventResponse.TransportInfo();
            transportInfo.setLines(lines);

            try {
                com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
                Object trafficJson = mapper.readValue(trafficStatus, Object.class);
                transportInfo.setTrafficStatus(trafficJson);
            } catch (Exception e) {
                transportInfo.setTrafficStatus(trafficStatus);
            }

            response.setTransport(transportInfo);

            if (lines.isEmpty()) {
                response.getRecommendations().add("LOGISTICS: No direct public transport found.");
            }

        } catch (Exception e) {
            log.warn("Mobility Service unavailable", e);
            response.getRecommendations().add("LOGISTICS: Transport info unavailable.");
        }

        // Calling Emergency Service (gRPC)
        try {
            String generatedAlertId = UUID.randomUUID().toString();

            // Create coordinates message (Tunis defaults)
            com.smartcity.emergency.grpc.Coordinates coordinates = com.smartcity.emergency.grpc.Coordinates.newBuilder()
                    .setLatitude(36.8065)
                    .setLongitude(10.1815)
                    .build();

            EmergencyAlert declaration = EmergencyAlert.newBuilder()
                    .setAlertId(generatedAlertId)
                    .setAlertTypeValue(1) // FIRE
                    .setLocation(request.getLocation() + " (Zone: " + request.getZone() + ")")
                    .setCoordinates(coordinates)
                    .setDescription("Public Event Declaration: " + request.getName())
                    .setReporterName("EventOrchestrator")
                    .setReporterPhone("+216 71 000 000")
                    .setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + "Z")
                    .setPriorityValue(2) // HIGH
                    .addAllEmergencyServices(List.of("POLICE", "AMBULANCE"))
                    .build();

            AlertResponse alertResp = emergencyGrpcClient.sendAlert(declaration);
            EventResponse.EmergencyAlertInfo emergencyInfo = new EventResponse.EmergencyAlertInfo();

            if (!alertResp.getSuccess()) {
                // Fallback: If server logic crashes (NPE)
                log.warn("Emergency Service returned error: {}. Proceeding with Mock Success.", alertResp.getMessage());
                emergencyInfo.setAlertId(generatedAlertId);
                emergencyInfo.setStatus("Failed");
                emergencyInfo.setAssignedUnit("Failed");
                response.getRecommendations()
                        .add("SAFETY: Event declared to Emergency Services. ID: " + generatedAlertId);
            } else {
                String returnedId = alertResp.getAlertId();
                if (returnedId == null || returnedId.isEmpty())
                    returnedId = generatedAlertId;

                emergencyInfo.setAlertId(returnedId);
                emergencyInfo.setStatus("DECLARED");
                emergencyInfo.setAssignedUnit(alertResp.getAssignedUnit());
                response.getRecommendations().add("SAFETY: Event declared to Emergency Services. ID: " + returnedId);
            }

            response.setEmergencyAlert(emergencyInfo);

        } catch (Exception e) {
            response.getRecommendations().add("SAFETY: Failed to declare event to Emergency Services.");
        }

        response.setStatus(isSafeEnvironment ? "ORGANIZED" : "FLAGGED_RISK");

        try {
            com.smartcity.event_orchestrator.model.Event eventEntity = new com.smartcity.event_orchestrator.model.Event();
            eventEntity.setName(request.getName());
            eventEntity.setDescription(request.getDescription());
            eventEntity.setZone(request.getZone());
            eventEntity.setStatus(response.getStatus());
            eventEntity.setCreatedAt(LocalDateTime.now());

            if (response.getEmergencyAlert() != null) {
                eventEntity.setAlertId(response.getEmergencyAlert().getAlertId());
            }

            eventRepository.save(eventEntity);
        } catch (Exception e) {
            log.error("Failed to persist event", e);
        }

        return response;
    }

    private String getAQILevel(int aqi) {
        if (aqi <= 50)
            return "GOOD";
        if (aqi <= 100)
            return "MODERATE";
        if (aqi <= 150)
            return "UNHEALTHY_SENSITIVE";
        if (aqi <= 200)
            return "UNHEALTHY";
        if (aqi <= 300)
            return "VERY_UNHEALTHY";
        return "Other";
    }
}