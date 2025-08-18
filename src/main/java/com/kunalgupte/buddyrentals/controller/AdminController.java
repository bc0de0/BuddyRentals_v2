package com.kunalgupte.buddyrentals.controller;

import com.kunalgupte.buddyrentals.dto.*;
import com.kunalgupte.buddyrentals.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final BuddyService buddyService;
    private final BookingService bookingService;
    private final PaymentService paymentService;
    private final VehicleService vehicleService;

    @Autowired
    public AdminController(
            UserService userService,
            BuddyService buddyService,
            BookingService bookingService,
            PaymentService paymentService,
            VehicleService vehicleService
    ) {
        this.userService = userService;
        this.buddyService = buddyService;
        this.bookingService = bookingService;
        this.paymentService = paymentService;
        this.vehicleService = vehicleService;
    }

    // ---------------- User Management ----------------
    @GetMapping("/users")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserDto user) {
        return userService.createUser(user);
    }

    @PutMapping("/users/{id}")
    public UserDto updateUser(@PathVariable Long id, @RequestBody UserDto user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // ---------------- Buddy Management ----------------
    @GetMapping("/buddies")
    public List<BuddyDto> getAllBuddies() {
        return buddyService.getAllBuddies();
    }

    @GetMapping("/buddies/{id}")
    public BuddyDto getBuddy(@PathVariable Long id) {
        return buddyService.getBuddyById(id);
    }

    // ---------------- Booking Oversight ----------------
    @GetMapping("/bookings")
    public List<BookingDto> getAllBookings(
            @RequestParam Optional<String> status,
            @RequestParam Optional<Long> buddyId,
            @RequestParam Optional<Long> customerId) {

        return bookingService.getAllBookings(status, buddyId, customerId);
    }

    // ---------------- Payment Oversight ----------------
    @GetMapping("/payments")
    public List<PaymentDto> getAllPayments(
            @RequestParam Optional<String> status,
            @RequestParam Optional<Long> bookingId) {

        return paymentService.getAllPayments(status, bookingId);
    }

    // ---------------- Vehicle Management ----------------
    @PostMapping("/vehicles")
    public VehicleDto addVehicle(@RequestBody VehicleDto vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    @PutMapping("/vehicles/{id}")
    public VehicleDto updateVehicle(@PathVariable Long id, @RequestBody VehicleDto vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }
}
