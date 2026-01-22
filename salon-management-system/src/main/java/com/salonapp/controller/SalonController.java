package com.salonapp.controller;

import com.salonapp.dto.SalonRequest;
import com.salonapp.entity.Salon;
import com.salonapp.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salons")
public class SalonController {

    @Autowired
    private SalonService salonService;

    // OWNER applies for salon
    @PostMapping("/apply")
    public Salon applyForSalon(
            @RequestParam Long ownerId,
            @RequestBody SalonRequest request) {
        return salonService.applyForSalon(ownerId, request);
    }

    // ADMIN approves salon
    @PutMapping("/{salonId}/approve")
    public Salon approveSalon(@PathVariable Long salonId) {
        return salonService.approveSalon(salonId);
    }

    // Get all salons
    @GetMapping
    public List<Salon> getAllSalons() {
        return salonService.getAllSalons();
    }
}
