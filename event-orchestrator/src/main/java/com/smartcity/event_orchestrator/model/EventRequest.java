package com.smartcity.event_orchestrator.model;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EventRequest {
    private String name;
    private String description;
    private String location;
    private String zone;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int expectedParticipants;
    private String eventType; // CONCERT, FESTIVAL, etc.
}