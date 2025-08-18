package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.Buddy;

public record VehicleDto(
        Long id,
        String registration,
        String vehicleType,
        String model,
        Buddy buddy
) {
    public void setBuddyId(Long buddyId) {
    }
}

