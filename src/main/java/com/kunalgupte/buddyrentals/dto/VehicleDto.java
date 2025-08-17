package com.kunalgupte.buddyrentals.dto;

public record VehicleDto(
        Long id,
        String licenseNumber,
        String vehicleType,
        String model,
        String color
) {}

