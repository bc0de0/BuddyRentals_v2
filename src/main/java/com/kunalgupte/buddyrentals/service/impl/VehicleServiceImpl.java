package com.kunalgupte.buddyrentals.service.impl;

import com.kunalgupte.buddyrentals.dto.VehicleDto;
import com.kunalgupte.buddyrentals.service.VehicleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {
    @Override
    public VehicleDto addVehicle(VehicleDto vehicle) {
        return null;
    }

    @Override
    public VehicleDto updateVehicle(Long id, VehicleDto vehicle) {
        return null;
    }

    @Override
    public VehicleDto getVehicleById(Long id) {
        return null;
    }

    @Override
    public List<VehicleDto> getAllVehicles() {
        return List.of();
    }
}
