package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.enums.BookingStatus;

import java.time.LocalDateTime;

public record BookingDto(
        Long id,
        Long rideRequestId,
        Long customerId,
        Long buddyId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Double fare,
        Double distanceKm,
        Integer durationMinutes,
        BookingStatus status,
        LocalDateTime createdAt,
        LocalDateTime completedAt,
        LocalDateTime cancelledAt
) {}

