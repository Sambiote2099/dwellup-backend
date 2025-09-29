package net.dwellup.realtor.repository;

import net.dwellup.realtor.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ImageRepository extends JpaRepository<Image, Long> {

    Optional<Image> findFirstByPropertyPropertyId(Long propertyId);
    Optional<Image> findFirstByUserId(Long userId);
    Optional<Image> findByProperty_PropertyId(Long propertyId);

    List<Image> findAllByProperty_PropertyId(Long propertyId);
    @Modifying
    @Transactional
    @Query("DELETE FROM Image i WHERE i.property.propertyId = :propertyId")
    void deleteImagesByPropertyId(@Param("propertyId") Long propertyId);
}
