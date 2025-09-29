package net.dwellup.realtor.repository;

import net.dwellup.realtor.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {
}