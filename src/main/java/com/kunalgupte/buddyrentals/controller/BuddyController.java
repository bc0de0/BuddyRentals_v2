package com.kunalgupte.buddyrentals.controller;

import com.kunalgupte.buddyrentals.dto.*;
import com.kunalgupte.buddyrentals.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/buddy")
public class BuddyController {

    private final BuddyService buddyService;
    private final VehicleService vehicleService;
    private final RideRequestService rideRequestService;
    private final BookingService bookingService;

    @Autowired
    public BuddyController(
            BuddyService buddyService,
            VehicleService vehicleService,
            RideRequestService rideRequestService,
            BookingService bookingService
    ) {
        this.buddyService = buddyService;
        this.vehicleService = vehicleService;
        this.rideRequestService = rideRequestService;
        this.bookingService = bookingService;
    }

    // ---------------- Profile ----------------
    @GetMapping("/profile")
    public BuddyDto getProfile() {
        // For now, assume the buddy is authenticated and we can get their ID from security context
        Long buddyId = getAuthenticatedBuddyId();
        return buddyService.getBuddyById(buddyId);
    }

    @PutMapping("/profile")
    public BuddyDto updateProfile(@RequestBody BuddyDto profile) {
        Long buddyId = getAuthenticatedBuddyId();
        return buddyService.updateBuddy(buddyId, profile);
    }

    // ---------------- Vehicle ----------------
    @PostMapping("/vehicle")
    public VehicleDto addVehicle(@RequestBody VehicleDto vehicle) {
        Long buddyId = getAuthenticatedBuddyId();
        vehicle.setBuddyId(buddyId);  // Assuming VehicleDto has a field for buddyId
        return vehicleService.addVehicle(vehicle);
    }

    @PutMapping("/vehicle/{id}")
    public VehicleDto updateVehicle(@PathVariable Long id, @RequestBody VehicleDto vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }

    // ---------------- Ride Requests ----------------
    @GetMapping("/available-requests")
    public List<RideRequestDto> getAvailableRequests(
            @RequestParam Optional<Double> lat,
            @RequestParam Optional<Double> lng,
            @RequestParam Optional<Double> radiusKm) {

        return rideRequestService.getAvailableRideRequests(lat, lng, radiusKm);
    }

    @PostMapping("/accept-request/{id}")
    public BookingDto acceptRequest(@PathVariable Long id) {
        Long buddyId = getAuthenticatedBuddyId();
        return rideRequestService.acceptRideRequest(id, buddyId);
    }

    @PostMapping("/complete-ride/{bookingId}")
    public BookingDto completeRide(@PathVariable Long bookingId) {
        return bookingService.completeBooking(bookingId);
    }

    // ---------------- Bookings ----------------
    @GetMapping("/bookings")
    public List<BookingDto> getBookings(@RequestParam Optional<String> status) {
        Long buddyId = getAuthenticatedBuddyId();
        return bookingService.getBookingsByBuddy(buddyId, status);
    }

    @GetMapping("/bookings/{id}")
    public BookingDto getBooking(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    // ---------------- Helper ----------------
    private Long getAuthenticatedBuddyId() {
        // TODO: Replace with actual authentication logic (e.g., SecurityContext)
        // For now, hardcode or mock
        return 1L;
    }
}
