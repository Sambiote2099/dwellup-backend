package net.dwellup.realtor.controller;

import net.dwellup.realtor.dto.ListingDTO;
import net.dwellup.realtor.service.ListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/listings")
@CrossOrigin(origins = "http://localhost:3000")
public class ListingController {

    private final ListingService listingService;

    @Autowired
    public ListingController(ListingService listingService) {
        this.listingService = listingService;
    }

    @PostMapping
    public ResponseEntity<Void> assignAgent(@RequestBody ListingDTO dto) {
        boolean ok = listingService.assignAgent(dto.getPropertyId(), dto.getAgentId());
        return ok ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<ListingDTO>> getAllListings() {
        List<ListingDTO> listings = listingService.getAllListings();
        return ResponseEntity.ok(listings);
    }

    @GetMapping("/{propertyId}")
    public ResponseEntity<ListingDTO> getListingById(@PathVariable Long propertyId) {
        ListingDTO listing = listingService.getListingById(propertyId);
        return listing != null ? ResponseEntity.ok(listing) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{propertyId}")
    public ResponseEntity<ListingDTO> updateListing(@PathVariable Long propertyId,
                                                    @RequestBody ListingDTO listingDTO) {
        ListingDTO updated = listingService.updateListing(propertyId, listingDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{propertyId}")
    public ResponseEntity<Void> deleteListing(@PathVariable Long propertyId) {
        boolean deleted = listingService.deleteListing(propertyId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
