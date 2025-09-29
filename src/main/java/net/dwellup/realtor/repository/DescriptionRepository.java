package net.dwellup.realtor.repository;

import net.dwellup.realtor.entity.Description;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DescriptionRepository extends JpaRepository<Description, Long> {
    Optional<Description> findByProperty_PropertyId(Long propertyId);
    void deleteByProperty_PropertyId(Long propertyId);
}