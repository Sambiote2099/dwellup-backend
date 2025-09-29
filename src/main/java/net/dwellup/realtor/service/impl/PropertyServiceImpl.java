package net.dwellup.realtor.service.impl;

import jakarta.transaction.Transactional;
import net.dwellup.realtor.entity.Description;
import net.dwellup.realtor.entity.Image;
import net.dwellup.realtor.entity.Property;
import net.dwellup.realtor.repository.DescriptionRepository;
import net.dwellup.realtor.repository.ImageRepository;
import net.dwellup.realtor.repository.ListingRepository;
import net.dwellup.realtor.repository.PropertyRepository;
import net.dwellup.realtor.service.PropertyService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class PropertyServiceImpl implements PropertyService{

    private final PropertyRepository propertyRepository;
    private final ImageRepository imageRepository;
    private final DescriptionRepository descriptionRepository;
    private final ListingRepository listingRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository,
                               ImageRepository imageRepository,
                               DescriptionRepository descriptionRepository,
                               ListingRepository listingRepository) {
        this.propertyRepository = propertyRepository;
        this.imageRepository = imageRepository;
        this.descriptionRepository = descriptionRepository;
        this.listingRepository = listingRepository;
    }

    @Override
    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    @Override
    @Transactional
    public void createPropertyWithDetails(Property property,
                                          List<MultipartFile> images,
                                          int thumbnailIndex,
                                          String address,
                                          String city,
                                          String state,
                                          String zipCode,
                                          int bedrooms,
                                          int bathrooms,
                                          double size) throws IOException {

        Property savedProperty = propertyRepository.save(property);

        Description description = Description.builder()
                .property(savedProperty)
                .address(address)
                .city(city)
                .state(state)
                .zipCode(zipCode)
                .numberOfBedroom(bedrooms)
                .numberOfBathroom(bathrooms)
                .size(size)
                .build();
        descriptionRepository.save(description);

        Image imageEntity = Image.builder()
                .property(savedProperty)
                .build();

        // Set preview (thumbnail) image
        MultipartFile thumbnailFile = images.get(thumbnailIndex);
        imageEntity.setPreviewImage(thumbnailFile.getBytes());

        // Fill image1–image5 with non-thumbnail files
        int imgCounter = 1;
        for (int i = 0; i < images.size(); i++) {
            if (i == thumbnailIndex) continue;
            MultipartFile file = images.get(i);
            if (file == null || file.isEmpty()) continue;

            byte[] data = file.getBytes();

            switch (imgCounter) {
                case 1 -> imageEntity.setImage1(data);
                case 2 -> imageEntity.setImage2(data);
                case 3 -> imageEntity.setImage3(data);
                case 4 -> imageEntity.setImage4(data);
                case 5 -> imageEntity.setImage5(data);
            }
            imgCounter++;
            if (imgCounter > 5) break;
        }

        imageRepository.save(imageEntity);
    }


    @Override
    @Transactional
    public void updatePropertyWithDetails(Property property,
                                          List<MultipartFile> images,
                                          Integer thumbnailIndex,
                                          String address,
                                          String city,
                                          String state,
                                          String zipCode,
                                          int bedrooms,
                                          int bathrooms,
                                          double size) throws IOException {


        Property existingProperty = propertyRepository.findById(property.getPropertyId())
                .orElseThrow(() -> new IllegalArgumentException("Property not found with ID: " + property.getPropertyId()));


        existingProperty.setPropertyType(property.getPropertyType());
        existingProperty.setDescription(property.getDescription());
        existingProperty.setPrice(property.getPrice());
        existingProperty.setStatus(property.getStatus());
        existingProperty.setListingDate(property.getListingDate());
        propertyRepository.save(existingProperty);


        Description description = descriptionRepository.findByProperty_PropertyId(property.getPropertyId())
                .orElseThrow(() -> new IllegalArgumentException("Description not found for property ID: " + property.getPropertyId()));

        description.setAddress(address);
        description.setCity(city);
        description.setState(state);
        description.setZipCode(zipCode);
        description.setNumberOfBedroom(bedrooms);
        description.setNumberOfBathroom(bathrooms);
        description.setSize(size);
        descriptionRepository.save(description);


        if (images != null && !images.isEmpty() && thumbnailIndex != null) {
            if (thumbnailIndex < 0 || thumbnailIndex >= images.size()) {
                throw new IllegalArgumentException("Invalid thumbnail index.");
            }

            Image image = imageRepository.findByProperty_PropertyId(property.getPropertyId())
                    .orElseGet(() -> Image.builder().property(existingProperty).build());

            MultipartFile thumbnailFile = images.get(thumbnailIndex);
            image.setPreviewImage(thumbnailFile.getBytes());

            // Reset all images
            image.setImage1(null);
            image.setImage2(null);
            image.setImage3(null);
            image.setImage4(null);
            image.setImage5(null);

            // Map remaining images
            int imgCounter = 1;
            for (int i = 0; i < images.size(); i++) {
                if (i == thumbnailIndex) continue;
                MultipartFile file = images.get(i);
                if (file == null || file.isEmpty()) continue;

                byte[] data = file.getBytes();

                switch (imgCounter) {
                    case 1 -> image.setImage1(data);
                    case 2 -> image.setImage2(data);
                    case 3 -> image.setImage3(data);
                    case 4 -> image.setImage4(data);
                    case 5 -> image.setImage5(data);
                }

                imgCounter++;
                if (imgCounter > 5) break;
            }

            imageRepository.save(image);
        }
    }
    @Transactional
    public void deletePropertyWithDetails(Long propertyId) {
        listingRepository.deleteByPropertyId(propertyId);
        imageRepository.deleteImagesByPropertyId(propertyId);
        descriptionRepository.deleteByProperty_PropertyId(propertyId);
        propertyRepository.deleteById(propertyId);
    }

}
