package com.kunalgupte.buddyrentals.entities;

import com.kunalgupte.buddyrentals.entities.enums.RideRequestStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ride_requests", indexes = {
        @Index(name = "idx_pickup_location", columnList = "pickupLatitude, pickupLongitude"),
        @Index(name = "idx_customer", columnList = "customer_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The customer making the request
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Pickup and drop addresses
    @Column(nullable = false)
    private String pickupAddress;

    @Column(nullable = false)
    private String dropAddress;

    // Pickup and drop coordinates for mapping
    private Double pickupLatitude;
    private Double pickupLongitude;

    private Double dropLatitude;
    private Double dropLongitude;

    // Fare details
    private Double estimatedFare;
    private Double finalFare;

    // Optional ride metadata
    private Double distanceKm;
    private Integer estimatedTimeMinutes;

    // Current status of the request
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RideRequestStatus status;

    // The buddy who accepted (null until accepted)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buddy_id")
    private Buddy acceptedBuddy;

    // Lifecycle timestamps
    private LocalDateTime requestedAt;
    private LocalDateTime acceptedAt;
    private LocalDateTime cancelledAt;
    private LocalDateTime expiredAt;

    // Link to the booking once created
    @OneToOne(mappedBy = "rideRequest", cascade = CascadeType.ALL)
    private Booking booking;

    // Automatically set defaults on creation
    @PrePersist
    protected void onCreate() {
        requestedAt = LocalDateTime.now();
        if (status == null) {
            status = RideRequestStatus.PENDING;
        }
    }
}
