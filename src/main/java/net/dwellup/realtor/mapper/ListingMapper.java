package net.dwellup.realtor.mapper;

import net.dwellup.realtor.dto.ListingDTO;
import net.dwellup.realtor.entity.Listing;

public class ListingMapper {

    public static ListingDTO toDto(Listing listing) {
        if (listing == null) {
            return null;
        }
        return ListingDTO.builder()
                .propertyId(listing.getPropertyId())
                .agentId(listing.getAgentId())
                .build();
    }

    public static Listing toEntity(ListingDTO listingDTO) {
        if (listingDTO == null) {
            return null;
        }
        return Listing.builder()
                .propertyId(listingDTO.getPropertyId())
                .agentId(listingDTO.getAgentId())
                .build();
    }
}
