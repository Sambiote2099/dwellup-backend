package net.dwellup.realtor.service;

import net.dwellup.realtor.dto.ListingDTO;

import java.util.List;

public interface ListingService {
    List<ListingDTO> getAllListings();
    ListingDTO getListingById(Long propertyId);
    ListingDTO updateListing(Long propertyId, ListingDTO listingDTO);
    boolean deleteListing(Long propertyId);
    boolean assignAgent(Long propertyId, Long agentId);
}
