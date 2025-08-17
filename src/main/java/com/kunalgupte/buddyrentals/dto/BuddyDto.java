package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.Vehicle;
import com.kunalgupte.buddyrentals.entities.valueobjects.Profile;

public record BuddyDto(
        Long id,
        String username,
        String email,
        String phone,
        Profile profile,
        Vehicle vehicle
) {}

