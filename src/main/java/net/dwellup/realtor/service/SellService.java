package net.dwellup.realtor.service;

import net.dwellup.realtor.entity.Sell;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SellService {
    Sell saveOrUpdateSell(Sell sell, MultipartFile[] images, Integer thumbnailIndex);
    Sell updateStatus(Long propertyId, String status);
    List<Sell> getAllSellRequests();
}
