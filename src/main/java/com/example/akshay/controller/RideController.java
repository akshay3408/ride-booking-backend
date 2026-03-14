package com.example.akshay.controller;

import com.example.akshay.dto.RideResponse;
import com.example.akshay.entity.Ride;
import com.example.akshay.entity.User;
import com.example.akshay.repository.UserRepository;
import com.example.akshay.service.RideService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ride")
public class RideController {
    private final RideService rideService;
    private final UserRepository userRepository;

    public RideController(RideService rideService,
                          UserRepository userRepository) {
        this.rideService = rideService;
        this.userRepository = userRepository;
    }

    @PostMapping("/book")
    public RideResponse bookRide(@RequestParam String pickup,
                                 @RequestParam String drop) {
        User user = userRepository.findById(1L).orElseThrow();

        Ride savedRide = rideService.bookRide(pickup, drop, user);

        return convertToResponse(savedRide);
    }

    // 📜 RIDE HISTORY
    @GetMapping("/history")
    public List<RideResponse> getRideHistory() {

        User user = userRepository.findById(1L).orElseThrow();

        return rideService.getRideHistory(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 🧾 RIDE RECEIPT
    @GetMapping("/receipt/{rideId}")
    public RideResponse getReceipt(@PathVariable Long rideId) {

        Ride ride = rideService.getRideById(rideId);

        return convertToResponse(ride);
    }

    // 🔁 Convert Ride → RideResponse
    private RideResponse convertToResponse(Ride ride) {

        RideResponse response = new RideResponse();

        response.setId(ride.getId());
        response.setPickupLocation(ride.getPickupLocation());
        response.setDropLocation(ride.getDropLocation());
        response.setDistanceKm(ride.getDistanceKm());
        response.setPrice(ride.getPrice());
        response.setStatus(ride.getStatus().name());

        return response;
    }

    private User getLoggedInUser() {
        return null;
    }
}
