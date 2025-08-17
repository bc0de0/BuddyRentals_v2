package com.kunalgupte.buddyrentals.entities.enums;

public enum RideRequestStatus {
    PENDING,   // waiting for a buddy
    ACCEPTED,  // a buddy accepted → booking is created
    CANCELLED, // cancelled by customer
    EXPIRED    // no buddy accepted within time
}
