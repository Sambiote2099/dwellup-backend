package net.dwellup.realtor.service;

import net.dwellup.realtor.dto.ImageDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ImageService {
    ImageDTO createImage(ImageDTO imageDTO);
    List<ImageDTO> getAllImages();
    ImageDTO getImageById(Long imageId);
    ImageDTO updateImage(Long imageId, ImageDTO imageDTO);
    boolean deleteImage(Long imageId);
    ImageDTO getFirstImageByPropertyId(Long propertyId);
    ImageDTO getFirstImageByUserId(Long userId);
    void saveProfilePicture(Long userId, MultipartFile file);

}
