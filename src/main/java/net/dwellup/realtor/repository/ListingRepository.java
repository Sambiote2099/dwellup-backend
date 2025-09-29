package net.dwellup.realtor.repository;

import net.dwellup.realtor.entity.Listing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListingRepository extends JpaRepository<Listing, Long> {
    void deleteByPropertyId(Long propertyId);
}