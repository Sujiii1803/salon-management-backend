package com.salonapp.service;

import com.salonapp.dto.SalonRequest;
import com.salonapp.entity.*;
import com.salonapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalonService {

    @Autowired
    private SalonRepository salonRepository;

    @Autowired
    private UserRepository userRepository;

    public Salon applyForSalon(Long ownerId, SalonRequest request) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        Salon salon = new Salon();
        salon.setOwner(owner);
        salon.setName(request.getName());
        salon.setAddress(request.getAddress());
        salon.setCity(request.getCity());

        return salonRepository.save(salon);
    }

    public Salon approveSalon(Long salonId) {
        Salon salon = salonRepository.findById(salonId)
                .orElseThrow(() -> new RuntimeException("Salon not found"));

        salon.setStatus(SalonStatus.APPROVED);
        return salonRepository.save(salon);
    }

    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }
}
