package net.dwellup.realtor.controller;

import net.dwellup.realtor.dto.ImageDTO;
import net.dwellup.realtor.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/images")
@CrossOrigin(origins = "http://localhost:3000")
public class ImageController {

    private final ImageService imageService;

    @Autowired
    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping
    public ResponseEntity<ImageDTO> createImage(@RequestBody ImageDTO imageDTO) {
        ImageDTO created = imageService.createImage(imageDTO);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<ImageDTO>> getAllImages() {
        List<ImageDTO> images = imageService.getAllImages();
        return ResponseEntity.ok(images);
    }

    @GetMapping("/{imageId}")
    public ResponseEntity<ImageDTO> getImageById(@PathVariable Long imageId) {
        ImageDTO image = imageService.getImageById(imageId);
        return ResponseEntity.ok(image);
    }

    @PutMapping("/{imageId}")
    public ResponseEntity<ImageDTO> updateImage(@PathVariable Long imageId,
                                                @RequestBody ImageDTO imageDTO) {
        ImageDTO updated = imageService.updateImage(imageId, imageDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{imageId}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long imageId) {
        boolean deleted = imageService.deleteImage(imageId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // ========== IMAGE BY PROPERTY ID (Preview + image1-5) ==========

    @GetMapping(value = "/preview/property/{propertyId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getPreviewImageByPropertyId(@PathVariable Long propertyId) {
        ImageDTO image = imageService.getFirstImageByPropertyId(propertyId);
        if (image != null && image.getPreviewImage() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getPreviewImage());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/image1/property/{propertyId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage1ByPropertyId(@PathVariable Long propertyId) {
        ImageDTO image = imageService.getFirstImageByPropertyId(propertyId);
        if (image != null && image.getImage1() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getImage1());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/image2/property/{propertyId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage2ByPropertyId(@PathVariable Long propertyId) {
        ImageDTO image = imageService.getFirstImageByPropertyId(propertyId);
        if (image != null && image.getImage2() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getImage2());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/image3/property/{propertyId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage3ByPropertyId(@PathVariable Long propertyId) {
        ImageDTO image = imageService.getFirstImageByPropertyId(propertyId);
        if (image != null && image.getImage3() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getImage3());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/image4/property/{propertyId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage4ByPropertyId(@PathVariable Long propertyId) {
        ImageDTO image = imageService.getFirstImageByPropertyId(propertyId);
        if (image != null && image.getImage4() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getImage4());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/image5/property/{propertyId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage5ByPropertyId(@PathVariable Long propertyId) {
        ImageDTO image = imageService.getFirstImageByPropertyId(propertyId);
        if (image != null && image.getImage5() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getImage5());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ========== ONLY PREVIEW IMAGE BY USER ID ==========

    @GetMapping(value = "/preview/user/{userId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getPreviewImageByUserId(@PathVariable Long userId) {
        ImageDTO image = imageService.getFirstImageByUserId(userId);
        if (image != null && image.getPreviewImage() != null) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
                    .body(image.getPreviewImage());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping(value = "/upload-profile/{userId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadProfilePicture(
            @PathVariable Long userId,
            @RequestParam("file") MultipartFile file) {
        try {
            imageService.saveProfilePicture(userId, file);
            return ResponseEntity.ok("Profile picture uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Upload failed: " + e.getMessage());
        }
    }

}

