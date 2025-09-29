package net.dwellup.realtor.service;

import net.dwellup.realtor.entity.Property;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface PropertyService {
    List<Property> getAllProperties();

    void createPropertyWithDetails(Property property,
                                   List<MultipartFile> images,
                                   int thumbnailIndex,
                                   String address,
                                   String city,
                                   String state,
                                   String zipCode,
                                   int bedrooms,
                                   int bathrooms,
                                   double size) throws IOException;
    void updatePropertyWithDetails(Property property,
                                   List<MultipartFile> images,
                                   Integer thumbnailIndex,
                                   String address,
                                   String city,
                                   String state,
                                   String zipCode,
                                   int bedrooms,
                                   int bathrooms,
                                   double size) throws IOException;
    void deletePropertyWithDetails(Long propertyId);}

