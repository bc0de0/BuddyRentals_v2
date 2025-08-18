package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.BuddyDto;
import com.kunalgupte.buddyrentals.entities.Buddy;
import com.kunalgupte.buddyrentals.entities.User;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

@Component
public class BuddyMapper {

    private final VehicleMapper vehicleMapper;
    private final LicenseMapper licenseMapper;

    public BuddyMapper(VehicleMapper vehicleMapper, LicenseMapper licenseMapper) {
        this.vehicleMapper = vehicleMapper;
        this.licenseMapper = licenseMapper;
    }

    // Entity -> DTO
    public BuddyDto toDto(Buddy buddy) {
        if (buddy == null) return null;

        return new BuddyDto(
                buddy.getId(),
                buddy.getUser() != null ? buddy.getUser().getId() : null,
                buddy.getUser() != null ? buddy.getUser().getUsername() : null,
                buddy.isActive(),
                licenseMapper.toDto(buddy.getLicense()),
                vehicleMapper.toDto(buddy.getVehicle())
        );
    }

    // DTO -> Entity
    public Buddy toEntity(BuddyDto dto, User user) {
        if (dto == null) return null;

        Buddy buddy = new Buddy();
        buddy.setId(dto.id());
        buddy.setUser(user);
        buddy.setActive(dto.active());
        buddy.setLicense(licenseMapper.toEntity(dto.license()));
        buddy.setVehicle(vehicleMapper.toEntity(dto.vehicle(), buddy)); // link back to buddy

        return buddy;
    }

    // List mapping
    public List<BuddyDto> toDtoList(List<Buddy> buddies) {
        if (buddies == null) return Collections.emptyList();
        return buddies.stream().map(this::toDto).toList();
    }

    public List<Buddy> toEntityList(List<BuddyDto> dtos, List<User> users) {
        if (dtos == null || users == null) return Collections.emptyList();

        return IntStream.range(0, dtos.size())
                .mapToObj(i -> toEntity(dtos.get(i), users.get(i)))
                .toList();
    }
}
