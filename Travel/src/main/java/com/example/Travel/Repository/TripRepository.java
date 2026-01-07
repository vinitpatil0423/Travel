package com.example.Travel.Repository;

import com.example.Travel.Model.Trip;
import com.example.Travel.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByUser(User user);
}
