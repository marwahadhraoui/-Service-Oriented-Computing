package com.smartcity.public_service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PublicServiceInput {
    private String name;
    private ServiceType type;
    private String description;
    private String address;
    private String zone;
    private String openingHours;
    private String contactEmail;
    private String contactPhone;
    private Double latitude;
    private Double longitude;
}
