package com.smartcity.mobility.model;

import jakarta.persistence.*;

@Entity
@Table(name = "transport_lines")
public class TransportLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lineNumber;
    private String type; // BUS, TRAIN, METRO
    private String route;
    private String status; // ACTIVE, INACTIVE, DELAYED

    // Constructors
    public TransportLine() {}

    public TransportLine(String lineNumber, String type, String route, String status) {
        this.lineNumber = lineNumber;
        this.type = type;
        this.route = route;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLineNumber() { return lineNumber; }
    public void setLineNumber(String lineNumber) { this.lineNumber = lineNumber; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}