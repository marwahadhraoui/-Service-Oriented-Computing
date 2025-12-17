package com.smartcity.mobility.controller;

import com.smartcity.mobility.model.Schedule;
import com.smartcity.mobility.model.TransportLine;
import com.smartcity.mobility.service.MobilityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mobility")
@CrossOrigin(origins = "*")
@Tag(name = "Mobility Service", description = "API pour la gestion des transports urbains intelligents")
public class MobilityController {

        @Autowired
        private MobilityService mobilityService;

        @GetMapping("/lines")
        @Operation(summary = "Obtenir toutes les lignes de transport", description = "Retourne la liste complète des lignes de bus, métro et train")
        public List<TransportLine> getAllLines() {
                return mobilityService.getAllLines();
        }

        @GetMapping("/lines/{lineNumber}")
        @Operation(summary = "Obtenir une ligne par son numéro")
        public TransportLine getLineByNumber(@PathVariable String lineNumber) {
                return mobilityService.getAllLines().stream()
                                .filter(line -> line.getLineNumber().equals(lineNumber))
                                .findFirst()
                                .orElse(null);
        }

        @GetMapping("/schedules/{lineNumber}")
        @Operation(summary = "Obtenir les horaires d'une ligne")
        public List<Schedule> getSchedulesByLine(@PathVariable String lineNumber) {
                return mobilityService.getAllSchedules().stream()
                                .filter(schedule -> schedule.getLineNumber().equals(lineNumber))
                                .toList();
        }

        @GetMapping("/traffic-status")
        @Operation(summary = "Obtenir le statut du trafic", description = "Retourne l'état général du trafic et les perturbations")
        public String getTrafficStatus() {
                return "{\"status\": \"MODERATE\", \"message\": \"Retards mineurs sur la ligne L1\"}";
        }

        @PostMapping("/lines")
        @Operation(summary = "Ajouter une nouvelle ligne", description = "Ajoute une nouvelle ligne de transport à la base de données")
        public TransportLine addLine(@RequestBody TransportLine line) {
                return mobilityService.saveLine(line);
        }

        @PostMapping("/schedules")
        @Operation(summary = "Ajouter un nouvel horaire", description = "Ajoute un nouvel horaire pour une ligne existante")
        public Schedule addSchedule(@RequestBody Schedule schedule) {
                return mobilityService.saveSchedule(schedule);
        }

}