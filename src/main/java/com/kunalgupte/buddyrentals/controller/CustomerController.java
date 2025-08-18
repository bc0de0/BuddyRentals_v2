package com.kunalgupte.buddyrentals.controller;

import com.kunalgupte.buddyrentals.dto.*;
import com.kunalgupte.buddyrentals.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;
    private final RideRequestService rideRequestService;
    private final BookingService bookingService;
    private final PaymentService paymentService;

    @Autowired
    public CustomerController(
            CustomerService customerService,
            RideRequestService rideRequestService,
            BookingService bookingService,
            PaymentService paymentService
    ) {
        this.customerService = customerService;
        this.rideRequestService = rideRequestService;
        this.bookingService = bookingService;
        this.paymentService = paymentService;
    }

    // ---------------- Profile ----------------
    @GetMapping("/profile")
    public CustomerDto getProfile() {
        Long customerId = getAuthenticatedCustomerId();
        return customerService.getCustomerById(customerId);
    }

    @PutMapping("/profile")
    public CustomerDto updateProfile(@RequestBody CustomerDto profile) {
        Long customerId = getAuthenticatedCustomerId();
        return customerService.updateCustomer(customerId, profile);
    }

    // ---------------- Ride Requests ----------------
    @PostMapping("/ride-request")
    public RideRequestDto createRideRequest(@RequestBody RideRequestDto request) {
        Long customerId = getAuthenticatedCustomerId();
        request = new RideRequestDto(
                request.id(),
                customerId,
                request.pickupAddress(),
                request.dropAddress(),
                request.pickupLatitude(),
                request.pickupLongitude(),
                request.dropLatitude(),
                request.dropLongitude(),
                request.estimatedFare(),
                request.status(),
                request.acceptedBuddyId(),
                request.requestedAt(),
                request.acceptedAt(),
                request.cancelledAt(),
                request.expiredAt()
        );
        return rideRequestService.createRideRequest(request);
    }

    @GetMapping("/ride-requests")
    public List<RideRequestDto> getRideRequests(@RequestParam Optional<String> status) {
        Long customerId = getAuthenticatedCustomerId();
        return rideRequestService.getRideRequestsByCustomer(customerId, status);
    }

    @GetMapping("/ride-requests/{id}")
    public RideRequestDto getRideRequest(@PathVariable Long id) {
        return rideRequestService.getRideRequestById(id);
    }

    @DeleteMapping("/ride-requests/{id}")
    public void cancelRideRequest(@PathVariable Long id) {
        rideRequestService.cancelRideRequest(id);
    }

    // ---------------- Bookings ----------------
    @GetMapping("/bookings")
    public List<BookingDto> getBookings(@RequestParam Optional<String> status) {
        Long customerId = getAuthenticatedCustomerId();
        return bookingService.getBookingsByCustomer(customerId, status);
    }

    @GetMapping("/bookings/{id}")
    public BookingDto getBooking(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    // ---------------- Payments ----------------
    @PostMapping("/payments")
    public PaymentDto makePayment(@RequestBody PaymentDto payment) {
        Long customerId = getAuthenticatedCustomerId();
        return paymentService.createPayment(payment, customerId);
    }

    @GetMapping("/payments")
    public List<PaymentDto> getPayments(@RequestParam Optional<String> status) {
        Long customerId = getAuthenticatedCustomerId();
        return paymentService.getPaymentsByCustomer(customerId, status);
    }

    // ---------------- Helper ----------------
    private Long getAuthenticatedCustomerId() {
        // TODO: Replace with actual authentication logic (e.g., SecurityContext)
        // For now, mock with a fixed customer ID
        return 1L;
    }
}
