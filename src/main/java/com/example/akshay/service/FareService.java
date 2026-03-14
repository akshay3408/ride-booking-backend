package com.example.akshay.service;

import org.springframework.stereotype.Service;

@Service
public class FareService {
    public double calculateFare(double distanceKm) {

        double baseFare = 50;
        double perKmRate = 12;
        double minimumFare = 80;

        double totalFare = baseFare +(distanceKm * perKmRate);

        return Math.max(totalFare,minimumFare);
    }
}
