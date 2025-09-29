package net.dwellup.realtor.service.impl;

import net.dwellup.realtor.entity.Sell;
import net.dwellup.realtor.repository.SellRepository;
import net.dwellup.realtor.service.SellService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class SellServiceImpl implements SellService {

    @Autowired
    private SellRepository sellRepository;

    @Override
    public Sell saveOrUpdateSell(Sell sell, MultipartFile[] images, Integer thumbnailIndex) {
        try {
            if (images != null && images.length > 0 && thumbnailIndex != null && thumbnailIndex >= 0 && thumbnailIndex < images.length) {
                MultipartFile thumbnailFile = images[thumbnailIndex];
                if (thumbnailFile != null && !thumbnailFile.isEmpty()) {
                    sell.setPreviewImage(thumbnailFile.getBytes());
                }

                // Clear any previous image data
                sell.setImage1(null);
                sell.setImage2(null);
                sell.setImage3(null);
                sell.setImage4(null);
                sell.setImage5(null);

                int imgCounter = 1;
                for (int i = 0; i < images.length; i++) {
                    if (i == thumbnailIndex) continue;

                    MultipartFile file = images[i];
                    if (file == null || file.isEmpty()) continue;

                    byte[] data = file.getBytes();

                    switch (imgCounter) {
                        case 1 -> sell.setImage1(data);
                        case 2 -> sell.setImage2(data);
                        case 3 -> sell.setImage3(data);
                        case 4 -> sell.setImage4(data);
                        case 5 -> sell.setImage5(data);
                    }

                    imgCounter++;
                    if (imgCounter > 5) break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // You might want to log this properly in production
        }

        return sellRepository.save(sell);
    }

    @Override
    public Sell updateStatus(Long propertyId, String status) {
        Sell sell = sellRepository.findById(propertyId).orElse(null);
        if (sell != null) {
            sell.setStatus(status);
            return sellRepository.save(sell);
        }
        return null;
    }

    @Override
    public List<Sell> getAllSellRequests() {
        return sellRepository.findAll();
    }
}
