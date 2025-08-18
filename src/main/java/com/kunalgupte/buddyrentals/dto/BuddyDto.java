package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.Vehicle;
import com.kunalgupte.buddyrentals.entities.valueobjects.Profile;

public record BuddyDto(
        Long id,          // Same as User ID
        Long userId,      // Reference to User
        String username,   // Optional: from User
        boolean active,    // Is the buddy available?
        LicenseDto license, // Embedded License info
        VehicleDto vehicle  // Optional summary of Vehicle

) {}

