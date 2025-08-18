package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.User;

public record CustomerDto(
        Long id,
        User user,
        String paymentPreference,
        Integer loyaltypoints

) {}

