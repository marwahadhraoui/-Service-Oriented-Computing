package com.smartcity.public_service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PublicService {
    private String id;
    private String name;
    private ServiceType type;
    private String description;
    private String address;
    private String zone;
    private String openingHours;
    private String contactEmail;
    private String contactPhone;
    private boolean isOpenNow;
    private Coordinates coordinates;
    private String createdAt;
}
