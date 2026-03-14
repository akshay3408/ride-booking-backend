package com.example.akshay.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RideResponse {
    private Long id;
    private String pickupLocation;
    private String dropLocation;
    private double distanceKm;
    private double price;
    private String status;

}
