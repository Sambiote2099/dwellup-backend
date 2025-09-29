package net.dwellup.realtor.controller;

import net.dwellup.realtor.entity.Sell;
import net.dwellup.realtor.service.SellService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/sells")
@CrossOrigin(origins = "http://localhost:3000")
public class SellController {

    @Autowired
    private SellService sellService;

    @PostMapping
    public ResponseEntity<Sell> createOrUpdateSell(
            @RequestParam("propertyType") String propertyType,
            @RequestParam("description") String description,
            @RequestParam("price") float price,
            @RequestParam("status") String status,
            @RequestParam("listingDate") String listingDate,
            @RequestParam("address") String address,
            @RequestParam("city") String city,
            @RequestParam("state") String state,
            @RequestParam("zipCode") String zipCode,
            @RequestParam("numberOfBedrooms") Integer numberOfBedrooms,
            @RequestParam("numberOfBathrooms") Integer numberOfBathrooms,
            @RequestParam("size") Float size,
            @RequestParam("userName") String userName,
            @RequestParam("userId") Long userId,
            @RequestParam(value = "images", required = false) MultipartFile[] images,
            @RequestParam(value = "thumbnailIndex", required = false) Integer thumbnailIndex) {

        Sell sell = new Sell();
        sell.setPropertyType(propertyType);
        sell.setDescription(description);
        sell.setPrice(price);
        sell.setStatus(status);
        sell.setListingDate(listingDate);
        sell.setAddress(address);
        sell.setCity(city);
        sell.setState(state);
        sell.setZipCode(zipCode);
        sell.setNumberOfBedroom(numberOfBedrooms);
        sell.setNumberOfBathroom(numberOfBathrooms);
        sell.setSize(size);
        sell.setUserName(userName);
        sell.setUserId(userId);

        Sell savedSell = sellService.saveOrUpdateSell(sell, images, thumbnailIndex);

        return ResponseEntity.ok(savedSell);
    }

    @PutMapping("/{propertyId}/status")
    public ResponseEntity<Sell> updatePropertyStatus(
            @PathVariable Long propertyId,
            @RequestParam String status) {

        Sell updatedSell = sellService.updateStatus(propertyId, status);

        if (updatedSell == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedSell);
    }

    @GetMapping
    public ResponseEntity<List<Sell>> getAllSellRequests() {
        List<Sell> sellRequests = sellService.getAllSellRequests();
        if (sellRequests.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(sellRequests);
    }
}
