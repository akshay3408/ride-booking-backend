package com.example.akshay.service;

import com.example.akshay.entity.*;
import com.example.akshay.repository.DriverRepository;
import com.example.akshay.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideService {
    private final RideRepository rideRepository;
    private final FareService fareService;
    private final DriverRepository driverRepository;
    private final NotificationService notificationService;

    public RideService(RideRepository rideRepository,
                       FareService fareService,
                       DriverRepository driverRepository,
                       NotificationService notificationService) {
        this.rideRepository = rideRepository;
        this.fareService = fareService;
        this.driverRepository = driverRepository;
        this.notificationService = notificationService;

    }

    public Ride bookRide(String pickup, String drop, User user) {

        double distance = 10.0; // temporary static
        double fare = fareService.calculateFare(distance);

        Ride ride = new Ride();
        ride.setPickupLocation(pickup);
        ride.setDropLocation(drop);
        ride.setDistanceKm(distance);
        ride.setPrice(fare);
        ride.setStatus(RideStatus.REQUESTED);
        ride.setUser(user);
        ride.setCreatedAt(LocalDateTime.now());

        List<Driver> availableDrivers = driverRepository.findByAvailableTrue();

        if (availableDrivers.isEmpty()) {
            ride.setStatus(RideStatus.REQUESTED);
        } else {
            Driver assignedDriver = availableDrivers.get(0); // basic matching

            assignedDriver.setAvailable(false);

            ride.setDriver(assignedDriver);
            ride.setStatus(RideStatus.ASSIGNED);
        }

        ride.setCreatedAt(LocalDateTime.now());

        // Save ride
        Ride savedRide = rideRepository.save(ride);

        // Send WebSocket notification
        notificationService.notifyDriver("New ride request from " + pickup + " to " + drop);

        return savedRide;
    }
    // 📜 GET RIDE HISTORY
    public List<Ride> getRideHistory(User user) {
        return rideRepository.findByUser(user);
    }

    // 🧾 GET SINGLE RIDE (FOR RECEIPT)
    public Ride getRideById(Long rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));
    }
}
