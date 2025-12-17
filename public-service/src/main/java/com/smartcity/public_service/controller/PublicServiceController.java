package com.smartcity.public_service.controller;

import com.smartcity.public_service.model.Coordinates;
import com.smartcity.public_service.model.PublicService;
import com.smartcity.public_service.model.PublicServiceInput;
import com.smartcity.public_service.model.ServiceType;
import com.smartcity.public_service.repository.PublicServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/public-services")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PublicServiceController {

    private final PublicServiceRepository publicServiceRepository;

    // === REST ENDPOINTS ===

    @GetMapping
    public List<PublicService> getAllPublicServices() {
        return publicServiceRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicService> getPublicServiceById(@PathVariable String id) {
        return publicServiceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PublicService> createPublicService(@RequestBody PublicServiceInput input) {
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
                true, // Default to open
                coordinates,
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        PublicService savedService = publicServiceRepository.save(newService);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedService);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublicService> updatePublicService(@PathVariable String id,
            @RequestBody PublicServiceInput input) {
        return publicServiceRepository.findById(id).map(existingService -> {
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

            PublicService updatedService = publicServiceRepository.save(existingService);
            return ResponseEntity.ok(updatedService);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublicService(@PathVariable String id) {
        if (publicServiceRepository.existsById(id)) {
            publicServiceRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // === GRAPHQL QUERIES ===

    @QueryMapping
    public List<PublicService> publicServices() {
        return publicServiceRepository.findAll();
    }

    @QueryMapping
    public PublicService publicService(@Argument String id) {
        return publicServiceRepository.findById(id).orElse(null);
    }

    @QueryMapping
    public List<PublicService> servicesByType(@Argument ServiceType type) {
        return publicServiceRepository.findAll().stream()
                .filter(service -> service.getType() == type)
                .collect(Collectors.toList());
    }

    @QueryMapping
    public List<PublicService> servicesByZone(@Argument String zone) {
        return publicServiceRepository.findAll().stream()
                .filter(service -> service.getZone().equalsIgnoreCase(zone))
                .collect(Collectors.toList());
    }

    @QueryMapping
    public List<PublicService> searchServices(
            @Argument ServiceType type,
            @Argument String zone,
            @Argument Boolean isOpenNow) {

        return publicServiceRepository.findAll().stream()
                .filter(service -> type == null || service.getType() == type)
                .filter(service -> zone == null || service.getZone().equalsIgnoreCase(zone))
                .filter(service -> isOpenNow == null || service.isOpenNow() == isOpenNow)
                .collect(Collectors.toList());
    }

    // === GRAPHQL MUTATIONS ===

    @MutationMapping
    public PublicService addPublicService(@Argument PublicServiceInput input) {
        // Reuse logic but return entity directly for GraphQL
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
                true,
                coordinates,
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        return publicServiceRepository.save(newService);
    }

    @MutationMapping(name = "updatePublicService")
    public PublicService updatePublicServiceGraphQL(@Argument String id, @Argument PublicServiceInput input) {
        return publicServiceRepository.findById(id).map(existingService -> {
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
            return publicServiceRepository.save(existingService);
        }).orElse(null);
    }

    @MutationMapping(name = "deletePublicService")
    public boolean deletePublicServiceGraphQL(@Argument String id) {
        if (publicServiceRepository.existsById(id)) {
            publicServiceRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
