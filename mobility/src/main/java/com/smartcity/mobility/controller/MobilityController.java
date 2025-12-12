package com.smartcity.mobility.controller;

import com.smartcity.mobility.model.Schedule;
import com.smartcity.mobility.model.TransportLine;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/mobility")
@CrossOrigin(origins = "*")
@Tag(name = "Mobility Service", description = "API pour la gestion des transports urbains intelligents")
public class MobilityController {

    // Données mockées pour le développement
    private List<TransportLine> transportLines = Arrays.asList(
            new TransportLine("L1", "BUS", "Centre Ville - Université", "ACTIVE"),
            new TransportLine("L2", "METRO", "Nord - Sud", "ACTIVE"),
            new TransportLine("L3", "TRAIN", "Gare Centrale - Aéroport", "DELAYED")
    );

    private List<Schedule> schedules = new ArrayList<>(
            Arrays.asList(
                    new Schedule("L1", "Centre Ville", "Université",
                            "8:00", "08:30", "ON_TIME"),
                    new Schedule("L1", "Université", "Centre Ville",
                            "09:00", "09:30", "DELAYED"),
                    new Schedule("L2", "Station Nord", "Station Sud",
                            "10:00", "10:20", "ON_TIME")
            )
    );


    @GetMapping("/lines")
    @Operation(summary = "Obtenir toutes les lignes de transport",
            description = "Retourne la liste complète des lignes de bus, métro et train")
    public List<TransportLine> getAllLines() {
        return transportLines;
    }

    @GetMapping("/lines/{lineNumber}")
    @Operation(summary = "Obtenir une ligne par son numéro")
    public TransportLine getLineByNumber(@PathVariable String lineNumber) {
        return transportLines.stream()
                .filter(line -> line.getLineNumber().equals(lineNumber))
                .findFirst()
                .orElse(null);
    }

    @GetMapping("/schedules/{lineNumber}")
    @Operation(summary = "Obtenir les horaires d'une ligne")
    public List<Schedule> getSchedulesByLine(@PathVariable String lineNumber) {
        return schedules.stream()
                .filter(schedule -> schedule.getLineNumber().equals(lineNumber))
                .toList();
    }

    @GetMapping("/traffic-status")
    @Operation(summary = "Obtenir le statut du trafic",
            description = "Retourne l'état général du trafic et les perturbations")
    public String getTrafficStatus() {
        return "{\"status\": \"MODERATE\", \"message\": \"Retards mineurs sur la ligne L1\"}";
    }

//    @PostMapping("/schedules")
//    @Operation(summary = "Ajouter un nouvel horaire")
//    public Schedule addSchedule(@RequestBody Schedule schedule) {
//        // Pour l'instant, on ajoute juste à la liste mockée
//        schedules.add(schedule);
//        return schedule;
//    }
}