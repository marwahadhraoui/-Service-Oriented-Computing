package com.smartcity.public_service.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "public_services")
public class PublicService {
    @Id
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

    @Embedded
    private Coordinates coordinates;
    private String createdAt;
}
