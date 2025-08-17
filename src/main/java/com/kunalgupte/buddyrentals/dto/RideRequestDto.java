package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.enums.RideRequestStatus;

import java.time.LocalDateTime;

public record RideRequestDto(
        Long id,
        Long customerId,
        String pickupAddress,
        String dropAddress,
        Double pickupLatitude,
        Double pickupLongitude,
        Double dropLatitude,
        Double dropLongitude,
        Double estimatedFare,
        RideRequestStatus status,
        Long acceptedBuddyId,
        LocalDateTime requestedAt,
        LocalDateTime acceptedAt,
        LocalDateTime cancelledAt,
        LocalDateTime expiredAt
) {}

