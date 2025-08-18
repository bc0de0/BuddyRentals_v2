package com.kunalgupte.buddyrentals.service;

import com.kunalgupte.buddyrentals.dto.VehicleDto;

import java.util.List;

public interface VehicleService {

    VehicleDto addVehicle(VehicleDto vehicle);

    VehicleDto updateVehicle(Long id, VehicleDto vehicle);

    VehicleDto getVehicleById(Long id);

    List<VehicleDto> getAllVehicles();
}

