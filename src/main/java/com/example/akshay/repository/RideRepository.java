package com.example.akshay.repository;


import com.example.akshay.entity.Ride;
import com.example.akshay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByUserId(Long userId);

    List<Ride> findByUser(User user);
}
