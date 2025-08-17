package com.kunalgupte.buddyrentals.controller;

import com.kunalgupte.buddyrentals.dto.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    // User management
    @GetMapping("/users")
    public List<UserDto> getAllUsers() {}

    @GetMapping("/users/{id}")
    public UserDto getUser(@PathVariable Long id) {}

    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserDto user) {}

    @PutMapping("/users/{id}")
    public UserDto updateUser(@PathVariable Long id, @RequestBody UserDto user) {}

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {}

    // Buddy management
    @GetMapping("/buddies")
    public List<BuddyDto> getAllBuddies() {}

    @GetMapping("/buddies/{id}")
    public BuddyDto getBuddy(@PathVariable Long id) {}

    // Booking oversight
    @GetMapping("/bookings")
    public List<BookingDto> getAllBookings(
            @RequestParam Optional<String> status,
            @RequestParam Optional<Long> buddyId,
            @RequestParam Optional<Long> customerId) {}

    // Payment oversight
    @GetMapping("/payments")
    public List<PaymentDto> getAllPayments(
            @RequestParam Optional<String> status,
            @RequestParam Optional<Long> bookingId) {}

    // Vehicle management
    @PostMapping("/vehicles")
    public VehicleDto addVehicle(@RequestBody VehicleDto vehicle) {}

    @PutMapping("/vehicles/{id}")
    public VehicleDto updateVehicle(@PathVariable Long id, @RequestBody VehicleDto vehicle) {}
}

