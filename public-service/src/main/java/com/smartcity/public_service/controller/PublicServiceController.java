package com.smartcity.public_service.controller;

import com.smartcity.public_service.model.Coordinates;
import com.smartcity.public_service.model.PublicService;
import com.smartcity.public_service.model.PublicServiceInput;
import com.smartcity.public_service.model.ServiceType;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Controller
public class PublicServiceController {
    private final List<PublicService> publicServices = new ArrayList<>();

    public PublicServiceController() {
        initializeMockData();
    }

    private void initializeMockData() {
        // Bibliothèques
        publicServices.add(createService(
                "Bibliothèque Centrale", ServiceType.LIBRARY,
                "Bibliothèque principale de la ville avec plus de 50,000 livres",
                "123 Avenue de la République, Centre Ville", "Centre Ville",
                "09:00-18:00 (Lun-Sam)", "biblio@ville.fr", "01 23 45 67 89",
                true, 36.8065, 10.1815
        ));

        publicServices.add(createService(
                "Bibliothèque du Nord", ServiceType.LIBRARY,
                "Bibliothèque de quartier avec section jeunesse",
                "45 Rue des Lilas, Quartier Nord", "Nord",
                "10:00-17:00 (Mar-Sam)", "biblio-nord@ville.fr", "01 23 45 67 90",
                true, 36.8123, 10.1723
        ));

        // Parcs
        publicServices.add(createService(
                "Parc Central", ServiceType.PARK,
                "Grand parc avec aires de jeux et terrains de sport",
                "Avenue Habib Bourguiba", "Centre Ville",
                "06:00-22:00 (Tous les jours)", null, null,
                true, 36.7987, 10.1754
        ));

        publicServices.add(createService(
                "Jardin Botanique", ServiceType.PARK,
                "Jardin avec collection de plantes méditerranéennes",
                "Rue de la Flore, Quartier Sud", "Sud",
                "08:00-19:00 (Tous les jours)", "jardin@ville.fr", "01 23 45 67 91",
                true, 36.8021, 10.1892
        ));

        // Centres sportifs
        publicServices.add(createService(
                "Complexe Sportif Municipal", ServiceType.SPORTS_CENTER,
                "Complexe avec piscine, gymnase et terrains extérieurs",
                "Avenue des Sports", "Est",
                "07:00-22:00 (Lun-Dim)", "sports@ville.fr", "01 23 45 67 92",
                true, 36.8089, 10.1954
        ));

        // Centres de santé
        publicServices.add(createService(
                "Centre de Santé Urbain", ServiceType.HEALTH_CENTER,
                "Centre de soins primaires et prévention",
                "78 Rue de la Santé", "Ouest",
                "08:00-17:00 (Lun-Ven)", "sante@ville.fr", "01 23 45 67 93",
                true, 36.7954, 10.1654
        ));
    }

    private PublicService createService(String name, ServiceType type, String description,
                                        String address, String zone, String openingHours,
                                        String contactEmail, String contactPhone, boolean isOpenNow,
                                        double lat, double lon) {
        return new PublicService(
                UUID.randomUUID().toString(),
                name, type, description, address, zone, openingHours,
                contactEmail, contactPhone, isOpenNow,
                new Coordinates(lat, lon),
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    // === QUERIES ===

    @QueryMapping
    public List<PublicService> publicServices() {
        return publicServices;
    }

    @QueryMapping
    public PublicService publicService(@Argument String id) {
        return publicServices.stream()
                .filter(service -> service.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @QueryMapping
    public List<PublicService> servicesByType(@Argument ServiceType type) {
        return publicServices.stream()
                .filter(service -> service.getType() == type)
                .collect(Collectors.toList());
    }

    @QueryMapping
    public List<PublicService> servicesByZone(@Argument String zone) {
        return publicServices.stream()
                .filter(service -> service.getZone().equalsIgnoreCase(zone))
                .collect(Collectors.toList());
    }

    @QueryMapping
    public List<PublicService> searchServices(
            @Argument ServiceType type,
            @Argument String zone,
            @Argument Boolean isOpenNow) {

        return publicServices.stream()
                .filter(service -> type == null || service.getType() == type)
                .filter(service -> zone == null || service.getZone().equalsIgnoreCase(zone))
                .filter(service -> isOpenNow == null || service.isOpenNow() == isOpenNow)
                .collect(Collectors.toList());
    }

    // === MUTATIONS ===

    @MutationMapping
    public PublicService addPublicService(@Argument PublicServiceInput input) {
        Coordinates coordinates = null;
        if (input.getLatitude() != null && input.getLongitude() != null) {
            coordinates = new Coordinates(input.getLatitude(), input.getLongitude());
        }
        PublicService newService = new PublicService(
                UUID.randomUUID().toString(),
                input.getName(),
                input.getType(),
                input.getDescription(),
                input.getAddress(),
                input.getZone(),
                input.getOpeningHours(),
                input.getContactEmail(),
                input.getContactPhone(),
                true, // Par défaut ouvert
                coordinates,
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );

        publicServices.add(newService);
        return newService;
    }

    @MutationMapping
    public PublicService updatePublicService(@Argument String id, @Argument PublicServiceInput input) {
        PublicService existingService = publicService(id);
        if (existingService != null) {
            existingService.setName(input.getName());
            existingService.setType(input.getType());
            existingService.setDescription(input.getDescription());
            existingService.setAddress(input.getAddress());
            existingService.setZone(input.getZone());
            existingService.setOpeningHours(input.getOpeningHours());
            existingService.setContactEmail(input.getContactEmail());
            existingService.setContactPhone(input.getContactPhone());

            if (input.getLatitude() != null && input.getLongitude() != null) {
                existingService.setCoordinates(new Coordinates(input.getLatitude(), input.getLongitude()));
            }


        }
        return existingService;
    }

    @MutationMapping
    public boolean deletePublicService(@Argument String id) {
        return publicServices.removeIf(service -> service.getId().equals(id));
    }
}

