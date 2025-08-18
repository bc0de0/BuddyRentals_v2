package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.VehicleDto;
import com.kunalgupte.buddyrentals.entities.Buddy;
import com.kunalgupte.buddyrentals.entities.Vehicle;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class VehicleMapper {

    // Entity -> DTO
    public VehicleDto toDto(Vehicle vehicle) {
        if (vehicle == null) return null;

        return new VehicleDto(
                vehicle.getId(),
                vehicle.getRegistrationNumber(),
                vehicle.getType(),
                vehicle.getModel(),
                vehicle.getBuddy() // optional, depending on your DTO
        );
    }

    // DTO -> Entity
    public Vehicle toEntity(VehicleDto dto, Buddy buddy) {
        if (dto == null) return null;

        Vehicle vehicle = new Vehicle();
        vehicle.setId(dto.id());
        vehicle.setRegistrationNumber(dto.registration());
        vehicle.setType(dto.vehicleType());
        vehicle.setModel(dto.model());
        vehicle.setBuddy(buddy); // set back-reference
        return vehicle;
    }

    // List mappings
    public List<VehicleDto> toDtoList(List<Vehicle> vehicles) {
        if (vehicles == null) return Collections.emptyList();
        return vehicles.stream().map(this::toDto).toList();
    }

    public List<Vehicle> toEntityList(List<VehicleDto> dtos, Buddy buddy) {
        if (dtos == null) return Collections.emptyList();
        return dtos.stream().map(dto -> toEntity(dto, buddy)).toList();
    }
}

