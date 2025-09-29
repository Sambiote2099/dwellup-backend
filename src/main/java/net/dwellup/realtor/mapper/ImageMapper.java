package net.dwellup.realtor.mapper;

import net.dwellup.realtor.dto.ImageDTO;
import net.dwellup.realtor.entity.Image;
import net.dwellup.realtor.entity.Property;

public class ImageMapper {

    public static ImageDTO toDto(Image image) {
        if (image == null) {
            return null;
        }

        return ImageDTO.builder()
                .imageId(image.getImageId())
                .userId(image.getUserId())
                .propertyId(image.getProperty() != null ? image.getProperty().getPropertyId() : null)
                .previewImage(image.getPreviewImage())
                .image1(image.getImage1())
                .image2(image.getImage2())
                .image3(image.getImage3())
                .image4(image.getImage4())
                .image5(image.getImage5())
                .build();
    }

    public static Image toEntity(ImageDTO dto) {
        if (dto == null) {
            return null;
        }

        Image image = new Image();
        image.setImageId(dto.getImageId());
        image.setUserId(dto.getUserId());

        if (dto.getPropertyId() != null) {
            Property property = new Property();
            property.setPropertyId(dto.getPropertyId());
            image.setProperty(property);
        }

        image.setPreviewImage(dto.getPreviewImage());
        image.setImage1(dto.getImage1());
        image.setImage2(dto.getImage2());
        image.setImage3(dto.getImage3());
        image.setImage4(dto.getImage4());
        image.setImage5(dto.getImage5());

        return image;
    }
}
