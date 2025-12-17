package com.smartcity.event_orchestrator.model;

import com.smartcity.event_orchestrator.client.TransportRestClient;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class EventResponse {
    private String eventId;
    private String status;
    private String message;
    private LocalDateTime timestamp;

    private PublicServiceInfo publicService;
    private AirQualityInfo airQuality;
    private TransportInfo transport;
    private EmergencyAlertInfo emergencyAlert;

    private List<String> recommendations;

    @Data
    public static class PublicServiceInfo {
        private String serviceId;
        private String name;
        private String type;
        private boolean success;
    }

    @Data
    public static class AirQualityInfo {
        private String zone;
        private int aqi;
        private String level;
        private boolean safeForEvent;
    }

    @Data
    public static class TransportInfo {
        private List<TransportRestClient.TransportLine> lines;
        private List<String> schedules;
        private Object trafficStatus; // Changed from String to Object to avoid double escaping
    }

    @Data
    public static class EmergencyAlertInfo {
        private String alertId;
        private String status;
        private String assignedUnit;
    }
}