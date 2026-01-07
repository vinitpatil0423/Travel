package com.example.Travel.Controller;

import com.example.Travel.Model.Trip;
import com.example.Travel.Model.User;
import com.example.Travel.Repository.TripRepository;
import com.example.Travel.dto.TripRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripRepository tripRepository;

    public TripController(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    // CREATE TRIP
    @PostMapping("/create")
    public ResponseEntity<?> createTrip(@RequestBody TripRequest request,
                                        Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        Trip trip = new Trip();
        trip.setSourceLocation(request.getSourceLocation());
        trip.setDestinationLocation(request.getDestinationLocation());
        trip.setUser(user);

        tripRepository.save(trip);

        return ResponseEntity.ok("Trip created successfully");
    }

    // GET MY TRIPS
    @GetMapping("/my")
    public ResponseEntity<List<Trip>> getMyTrips(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        List<Trip> trips = tripRepository.findByUser(user);

        return ResponseEntity.ok(trips);
    }
}
