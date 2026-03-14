package com.example.akshay.controller;

import com.example.akshay.entity.Driver;
import com.example.akshay.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/drivers")
public class DriverController {
    @Autowired
    private DriverRepository driverRepository;

    // Add Driver
    @PostMapping
    public Driver addDriver(@RequestBody Driver driver) {
        return driverRepository.save(driver);
    }

    // Get All Drivers
    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    // Update Driver Availability
    @PutMapping("/{id}/availability")
    public Driver updateAvailability(@PathVariable Long id, @RequestParam boolean available) {
        Driver driver = driverRepository.findById(id).orElseThrow();
        driver.setAvailable(available);
        return driverRepository.save(driver);
    }
}
