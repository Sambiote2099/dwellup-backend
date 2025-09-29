package net.dwellup.realtor.service.impl;

import net.dwellup.realtor.dto.ImageDTO;
import net.dwellup.realtor.entity.Image;
import net.dwellup.realtor.mapper.ImageMapper;
import net.dwellup.realtor.repository.ImageRepository;
import net.dwellup.realtor.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;


@Service
public class ImageServiceImpl implements ImageService {

    private final ImageRepository imageRepository;

    @Autowired
    public ImageServiceImpl(ImageRepository imageRepository) {
        this.imageRepository = imageRepository;
    }

    @Override
    public ImageDTO createImage(ImageDTO imageDTO) {
        Optional<Image> existing = imageRepository.findFirstByUserId(imageDTO.getUserId());

        Image image;
        if (existing.isPresent()) {
            image = existing.get();
            image.setPreviewImage(imageDTO.getPreviewImage());
        } else {
            image = ImageMapper.toEntity(imageDTO);
        }

        Image saved = imageRepository.save(image);
        return ImageMapper.toDto(saved);
    }


    @Override
    public List<ImageDTO> getAllImages() {
        List<Image> images = imageRepository.findAll();
        return images.stream()
                .map(ImageMapper::toDto)
                .toList();
    }

    @Override
    public ImageDTO getImageById(Long imageId) {
        Optional<Image> image = imageRepository.findById(imageId);
        return image.map(ImageMapper::toDto).orElse(null);
    }

    @Override
    public ImageDTO updateImage(Long imageId, ImageDTO imageDTO) {
        if (!imageRepository.existsById(imageId)) {
            return null;
        }
        Image image = ImageMapper.toEntity(imageDTO);
        image.setImageId(imageId);
        Image updatedImage = imageRepository.save(image);
        return ImageMapper.toDto(updatedImage);
    }

    @Override
    public boolean deleteImage(Long imageId) {
        if (imageRepository.existsById(imageId)) {
            imageRepository.deleteById(imageId);
            return true;
        }
        return false;
    }

    @Override
    public ImageDTO getFirstImageByPropertyId(Long propertyId) {
        Optional<Image> image = imageRepository.findFirstByPropertyPropertyId(propertyId);
        return image.map(ImageMapper::toDto).orElse(null);
    }

    @Override
    public ImageDTO getFirstImageByUserId(Long userId) {
        return imageRepository.findFirstByUserId(userId)
                .map(ImageMapper::toDto)
                .orElse(null);
    }

    @Override
    public void saveProfilePicture(Long userId, MultipartFile file) {
        try {
            byte[] imageBytes = file.getBytes();
            Optional<Image> optionalImage = imageRepository.findFirstByUserId(userId);

            if (optionalImage.isPresent()) {
                Image image = optionalImage.get();
                System.out.println("Updating profile picture for user " + userId);
                image.setPreviewImage(imageBytes);
                imageRepository.save(image);
            } else {
                Image image = new Image();
                image.setUserId(userId);
                image.setPreviewImage(imageBytes);
                imageRepository.save(image);
                System.out.println("Saving new profile picture for user " + userId);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to save profile picture", e);
        }
    }



}
