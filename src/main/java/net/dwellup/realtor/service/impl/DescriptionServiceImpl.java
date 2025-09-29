package net.dwellup.realtor.service.impl;

import net.dwellup.realtor.entity.Description;
import net.dwellup.realtor.repository.DescriptionRepository;
import net.dwellup.realtor.service.DescriptionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DescriptionServiceImpl implements DescriptionService {

    private final DescriptionRepository descriptionRepository;

    public DescriptionServiceImpl(DescriptionRepository descriptionRepository) {
        this.descriptionRepository = descriptionRepository;
    }

    @Override
    public List<Description> getAllDescriptions() {
        return descriptionRepository.findAll();
    }
}