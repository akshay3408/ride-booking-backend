package com.example.akshay.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleNumber;

    private String licenseNumber;

    private Boolean available = true;
    private Double currentLat;
    private Double currentLng;
    private double latitude;
    private double longitude;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
