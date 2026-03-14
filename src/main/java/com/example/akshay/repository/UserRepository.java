package com.example.akshay.repository;


import com.example.akshay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long > {
    // Custom query to find user by email
    Optional<User> findByEmail(String email);
}
