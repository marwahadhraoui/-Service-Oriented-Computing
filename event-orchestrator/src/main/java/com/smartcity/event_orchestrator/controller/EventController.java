package com.smartcity.event_orchestrator.controller;

import com.smartcity.event_orchestrator.model.EventRequest;
import com.smartcity.event_orchestrator.model.EventResponse;
import com.smartcity.event_orchestrator.service.EventOrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventController {
    @Autowired
    EventOrchestratorService eventOrchestratorService;

    @PostMapping("/create")
    public EventResponse createEvent(@RequestBody EventRequest eventRequest){
                return eventOrchestratorService.orchestrateEventCreation(eventRequest);
    }
}
