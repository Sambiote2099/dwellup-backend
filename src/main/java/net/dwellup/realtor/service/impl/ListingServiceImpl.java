package net.dwellup.realtor.service.impl;


import net.dwellup.realtor.dto.ListingDTO;
import net.dwellup.realtor.entity.Listing;
import net.dwellup.realtor.mapper.ListingMapper;
import net.dwellup.realtor.repository.ListingRepository;
import net.dwellup.realtor.repository.UserRepository;
import net.dwellup.realtor.service.ListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ListingServiceImpl implements ListingService {

    private final ListingRepository listingRepository;
    private final UserRepository userRepository;

    @Autowired
    public ListingServiceImpl(ListingRepository listingRepository,
                              UserRepository userRepository) {
        this.listingRepository = listingRepository;
        this.userRepository = userRepository;
    }

    @Override
    public boolean assignAgent(Long propertyId, Long agentId) {
        Optional<Listing> listingOpt = listingRepository.findById(propertyId);

        Listing listing;
        if (listingOpt.isPresent()) {
            listing = listingOpt.get();
            listing.setAgentId(agentId);
        } else {
            listing = new Listing();
            listing.setPropertyId(propertyId);
            listing.setAgentId(agentId);
        }
        listingRepository.save(listing);
        return true;
    }


    @Override
    public List<ListingDTO> getAllListings() {
        List<Listing> listings = listingRepository.findAll();
        return listings.stream()
                .map(ListingMapper::toDto)
                .toList();
    }

    @Override
    public ListingDTO getListingById(Long propertyId) {
        Optional<Listing> listing = listingRepository.findById(propertyId);
        return listing.map(ListingMapper::toDto).orElse(null);
    }

    @Override
    public ListingDTO updateListing(Long propertyId, ListingDTO listingDTO) {
        if (!listingRepository.existsById(propertyId)) {
            return null;
        }
        // Ensure the DTO has the correct propertyId
        listingDTO.setPropertyId(propertyId);

        Listing listing = ListingMapper.toEntity(listingDTO);
        Listing updatedListing = listingRepository.save(listing);
        return ListingMapper.toDto(updatedListing);
    }

    @Override
    public boolean deleteListing(Long propertyId) {
        if (listingRepository.existsById(propertyId)) {
            listingRepository.deleteById(propertyId);
            return true;
        }
        return false;
    }
}
