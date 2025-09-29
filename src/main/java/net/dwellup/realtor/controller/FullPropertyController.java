package net.dwellup.realtor.controller;

import net.dwellup.realtor.dto.FullPropertyDTO;
import net.dwellup.realtor.entity.Description;
import net.dwellup.realtor.entity.Property;
import net.dwellup.realtor.service.DescriptionService;
import net.dwellup.realtor.service.PropertyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/fullproperty")
@CrossOrigin(origins = "http://localhost:3000")
public class FullPropertyController {

    private final PropertyService propertyService;
    private final DescriptionService descriptionService;

    public FullPropertyController(PropertyService propertyService, DescriptionService descriptionService) {
        this.propertyService = propertyService;
        this.descriptionService = descriptionService;
    }

    @GetMapping
    public List<FullPropertyDTO> getAllFullProperties() {
        List<Property> properties = propertyService.getAllProperties();
        List<Description> descriptions = descriptionService.getAllDescriptions();


        Map<Long, Description> descriptionMap = descriptions.stream()
                .collect(Collectors.toMap(Description::getPropertyId, d -> d));


        return properties.stream()
                .map(p -> {
                    Description d = descriptionMap.get(p.getPropertyId());
                    if (d == null) return null;

                    return FullPropertyDTO.builder()
                            .propertyId(p.getPropertyId())
                            .propertyType(p.getPropertyType())
                            .description(p.getDescription())
                            .price(p.getPrice())
                            .status(p.getStatus())
                            .listingDate(p.getListingDate())

                            .address(d.getAddress())
                            .city(d.getCity())
                            .state(d.getState())
                            .zipCode(d.getZipCode())
                            .numberOfBedroom(d.getNumberOfBedroom())
                            .numberOfBathroom(d.getNumberOfBathroom())
                            .size(d.getSize())
                            .build();
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<String> createFullProperty(
            @RequestParam String propertyType,
            @RequestParam String description,
            @RequestParam double price,
            @RequestParam String status,
            @RequestParam String listingDate,
            @RequestParam String address,
            @RequestParam String city,
            @RequestParam String state,
            @RequestParam String zipCode,
            @RequestParam int numberOfBedrooms,
            @RequestParam int numberOfBathrooms,
            @RequestParam double size,
            @RequestParam(value = "images", required = false) List<MultipartFile> images,
            @RequestParam int thumbnailIndex
    ) {
        try {
            if (images == null || images.isEmpty()) {
                return ResponseEntity.badRequest().body("At least one image must be uploaded.");
            }

            if (thumbnailIndex < 0 || thumbnailIndex >= images.size()) {
                return ResponseEntity.badRequest().body("Invalid thumbnail index.");
            }

            Property property = Property.builder()
                    .propertyType(propertyType)
                    .description(description)
                    .price(price)
                    .status(status)
                    .listingDate(listingDate)
                    .build();

            propertyService.createPropertyWithDetails(
                    property,
                    images,
                    thumbnailIndex,
                    address,
                    city,
                    state,
                    zipCode,
                    numberOfBedrooms,
                    numberOfBathrooms,
                    size
            );

            return ResponseEntity.ok("Property added successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add property.");
        }
    }


    @PutMapping("/{propertyId}")
    public ResponseEntity<String> updateFullProperty(
            @PathVariable Long propertyId,
            @RequestParam String propertyType,
            @RequestParam String description,
            @RequestParam double price,
            @RequestParam String status,
            @RequestParam String listingDate,
            @RequestParam String address,
            @RequestParam String city,
            @RequestParam String state,
            @RequestParam String zipCode,
            @RequestParam int numberOfBedrooms,
            @RequestParam int numberOfBathrooms,
            @RequestParam double size,
            @RequestParam(value = "images", required = false) List<MultipartFile> images,
            @RequestParam(value = "thumbnailIndex", required = false) Integer thumbnailIndex
    ) {
        try {
            Property updatedProperty = Property.builder()
                    .propertyId(propertyId)
                    .propertyType(propertyType)
                    .description(description)
                    .price(price)
                    .status(status)
                    .listingDate(listingDate)
                    .build();

            propertyService.updatePropertyWithDetails(
                    updatedProperty,
                    images,
                    thumbnailIndex,
                    address,
                    city,
                    state,
                    zipCode,
                    numberOfBedrooms,
                    numberOfBathrooms,
                    size
            );

            return ResponseEntity.ok("Property updated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to update property.");
        }
    }

    @DeleteMapping("/{propertyId}")
    public ResponseEntity<String> deleteFullProperty(@PathVariable Long propertyId) {
        try {
            propertyService.deletePropertyWithDetails(propertyId);
            return ResponseEntity.ok("Property deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to delete property.");
        }
    }

}


