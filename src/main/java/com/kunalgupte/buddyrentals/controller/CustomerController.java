package com.kunalgupte.buddyrentals.controller;

import org.springframework.web.bind.annotation.*;

import com.kunalgupte.buddyrentals.dto.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    // Profile
    @GetMapping("/profile")
    public CustomerDto getProfile() {}

    @PutMapping("/profile")
    public CustomerDto updateProfile(@RequestBody CustomerDto profile) {}

    // Ride Requests
    @PostMapping("/ride-request")
    public RideRequestDto createRideRequest(@RequestBody RideRequestDto request) {}

    @GetMapping("/ride-requests")
    public List<RideRequestDto> getRideRequests(
            @RequestParam Optional<String> status) {}

    @GetMapping("/ride-requests/{id}")
    public RideRequestDto getRideRequest(@PathVariable Long id) {}

    @DeleteMapping("/ride-requests/{id}")
    public void cancelRideRequest(@PathVariable Long id) {}

    // Bookings
    @GetMapping("/bookings")
    public List<BookingDto> getBookings(
            @RequestParam Optional<String> status) {}

    @GetMapping("/bookings/{id}")
    public BookingDto getBooking(@PathVariable Long id) {}

    // Payments
    @PostMapping("/payments")
    public PaymentDto makePayment(@RequestBody PaymentDto payment) {}

    @GetMapping("/payments")
    public List<PaymentDto> getPayments(
            @RequestParam Optional<String> status) {}
}

