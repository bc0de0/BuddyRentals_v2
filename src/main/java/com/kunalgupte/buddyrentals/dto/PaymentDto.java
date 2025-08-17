package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.enums.PaymentMethod;
import com.kunalgupte.buddyrentals.entities.enums.PaymentStatus;

import java.time.LocalDateTime;

public record PaymentDto(
        Long id,
        Long bookingId,
        Double amount,
        PaymentMethod method,
        PaymentStatus status,
        LocalDateTime paidAt,
        LocalDateTime createdAt
) {}

