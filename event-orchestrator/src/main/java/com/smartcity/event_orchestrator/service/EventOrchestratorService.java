package com.smartcity.event_orchestrator.service;

import com.smartcity.emergency.grpc.AlertPriority;
import com.smartcity.emergency.grpc.AlertResponse;

import com.smartcity.emergency.grpc.AlertType;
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

@Service
@RequiredArgsConstructor
@Slf4j
public class EventOrchestratorService {

    private final GraphQLClient graphQLClient;
    private final SoapClient airQualityClient;
    private final TransportRestClient transportClient;
    private final EmergencyGrpcClient emergencyGrpcClient;


    public EventResponse orchestrateEventCreation(EventRequest request) {
        log.info("Orchestration de l'événement: {}", request.getName());

        EventResponse response = new EventResponse();
        response.setEventId("EVENT-" + System.currentTimeMillis());
        response.setTimestamp(LocalDateTime.now());
        response.setRecommendations(new ArrayList<>());

        // ---------------------
        // 1. Appel GraphQL
        // ---------------------
        try {
            log.info("Appel GraphQL...");
            String graphqlResp = graphQLClient.createEventService(
                    request.getName(),
                    request.getDescription(),
                    request.getLocation(),
                    request.getZone(),
                    request.getStartTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                    request.getEndTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            );

            if (graphqlResp != null && !graphqlResp.contains("error")) {
                response.setStatus("COMPLETED");
                response.getRecommendations().add("Service GraphQL créé avec succès");

                EventResponse.PublicServiceInfo publicService = new EventResponse.PublicServiceInfo();
                publicService.setName(request.getName());
                publicService.setType("EVENT");
                publicService.setSuccess(true);
                response.setPublicService(publicService);
            } else {
                response.setStatus("PARTIAL_SUCCESS");
                response.getRecommendations().add("Échec du service GraphQL");
            }

        } catch (Exception e) {
            response.setStatus("FAILED");
            response.getRecommendations().add("Erreur GraphQL: " + e.getMessage());
        }


        // ---------------------
        // 2. Appel SOAP
        // ---------------------
        try {
            log.info("Appel SOAP pour zone: {}", request.getZone());
            String soapResp = airQualityClient.checkAirQuality(request.getZone());
            int aqi = extractAQIFromResponse(soapResp);

            EventResponse.AirQualityInfo airQuality = new EventResponse.AirQualityInfo();
            airQuality.setZone(request.getZone());
            airQuality.setAqi(aqi);
            airQuality.setLevel(getAQILevel(aqi));
            airQuality.setSafeForEvent(aqi < 100);

            response.setAirQuality(airQuality);
            response.getRecommendations().add("AQI pour " + request.getZone() + ": " + aqi);

        } catch (Exception e) {
            response.getRecommendations().add("Erreur SOAP: " + e.getMessage());
        }


        // ---------------------
        // 3. Appel REST Transport
        // ---------------------
        try {
            log.info("Appel REST Transport...");
            List<TransportRestClient.TransportLine> lines = transportClient.getTransportLines(request.getZone());
            List<TransportRestClient.Schedule> allSchedules = new ArrayList<>();

            for (TransportRestClient.TransportLine line : lines) {
                allSchedules.addAll(transportClient.getSchedules(line.getLineNumber()));
            }

            String trafficStatus = transportClient.getTrafficStatus(request.getZone());

            EventResponse.TransportInfo transportInfo = new EventResponse.TransportInfo();
            transportInfo.setLines(lines);
            transportInfo.setSchedules(allSchedules);
            transportInfo.setTrafficStatus(trafficStatus);

            response.setTransport(transportInfo);

        } catch (Exception e) {
            response.getRecommendations().add("Erreur Transport: " + e.getMessage());
        }


        // ---------------------
        // 4. Appel gRPC Emergency
        // ---------------------
        try {
            log.info("Appel gRPC EmergencyService...");

            EmergencyAlert alert = EmergencyAlert.newBuilder()
                    .setAlertType(AlertType.OTHER)
                    .setLocation(request.getLocation())
                    .setDescription("Événement prévu: " + request.getName())
                    .setReporterName("Orchestrateur")
                    .setReporterPhone("N/A")
                    .setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .setPriority(AlertPriority.MEDIUM)
                    .addAllEmergencyServices(List.of("AMB-001", "FIR-001"))
                    .build();

            AlertResponse alertResp = emergencyGrpcClient.sendAlert(alert);

            EventResponse.EmergencyAlertInfo emergencyInfo = new EventResponse.EmergencyAlertInfo();
            emergencyInfo.setAlertId(alertResp.getAlertId());
            emergencyInfo.setStatus(alertResp.getSuccess() ? "ACKNOWLEDGED" : "FAILED");
            emergencyInfo.setAssignedUnit(alertResp.getAssignedUnit());

            response.setEmergencyAlert(emergencyInfo);
            response.getRecommendations().add("Alerte gRPC envoyée: " + alertResp.getAlertId());

        } catch (Exception e) {
            log.error("Erreur gRPC EmergencyService", e);
            response.getRecommendations().add("Erreur gRPC Emergency: " + e.getMessage());
        }


        return response;
    }




    // ---------------------
    // Utils
    // ---------------------
    private int extractAQIFromResponse(String soapResp) {
        try {
            if (soapResp.contains("<aqi>")) {
                int start = soapResp.indexOf("<aqi>") + 5;
                int end = soapResp.indexOf("</aqi>", start);
                return Integer.parseInt(soapResp.substring(start, end).trim());
            }
            return -1;
        } catch (Exception e) {
            return -1;
        }
    }

    private String getAQILevel(int aqi) {
        if (aqi <= 50) return "EXCELLENT";
        if (aqi <= 100) return "BON";
        if (aqi <= 150) return "MODÉRÉ";
        if (aqi <= 200) return "MAUVAIS";
        if (aqi <= 300) return "TRÈS MAUVAIS";
        return "DANGEREUX";
    }
}
