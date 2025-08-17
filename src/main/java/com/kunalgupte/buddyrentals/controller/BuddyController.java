package com.kunalgupte.buddyrentals.controller;

import com.kunalgupte.buddyrentals.dto.BookingDto;
import com.kunalgupte.buddyrentals.dto.BuddyDto;
import com.kunalgupte.buddyrentals.dto.RideRequestDto;
import com.kunalgupte.buddyrentals.dto.VehicleDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/buddy")
public class BuddyController {

    // Profile
    @GetMapping("/profile")
    public BuddyDto getProfile() {}

    @PutMapping("/profile")
    public BuddyDto updateProfile(@RequestBody BuddyDto profile) {}

    // Vehicle
    @PostMapping("/vehicle")
    public VehicleDto addVehicle(@RequestBody VehicleDto vehicle) {}

    @PutMapping("/vehicle/{id}")
    public VehicleDto updateVehicle(@PathVariable Long id, @RequestBody VehicleDto vehicle) {}

    // Ride Requests
    @GetMapping("/available-requests")
    public List<RideRequestDto> getAvailableRequests(
            @RequestParam Optional<Double> lat,
            @RequestParam Optional<Double> lng,
            @RequestParam Optional<Double> radiusKm) {}

    @PostMapping("/accept-request/{id}")
    public BookingDto acceptRequest(@PathVariable Long id) {}

    @PostMapping("/complete-ride/{bookingId}")
    public BookingDto completeRide(@PathVariable Long bookingId) {}

    @GetMapping("/bookings")
    public List<BookingDto> getBookings(
            @RequestParam Optional<String> status) {}

    @GetMapping("/bookings/{id}")
    public BookingDto getBooking(@PathVariable Long id) {}
}

