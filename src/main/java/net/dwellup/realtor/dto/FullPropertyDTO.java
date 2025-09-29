package net.dwellup.realtor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FullPropertyDTO {
    private Long propertyId;
    private String propertyType;
    private String description;
    private double price;
    private String status;
    private String listingDate;

    private String address;
    private String city;
    private String state;
    private String zipCode;
    private int numberOfBedroom;
    private int numberOfBathroom;
    private double size;
}
