package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.ProfileDto;
import com.kunalgupte.buddyrentals.entities.valueobjects.Profile;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class ProfileMapper {

    // Entity -> DTO
    public ProfileDto toDto(Profile profile) {
        if (profile == null) return null;

        return new ProfileDto(
                profile.firstName(),
                profile.lastName(),
                profile.phoneNumber(),
                profile.addressLine1(),
                profile.addressLine2(),
                profile.city(),
                profile.state(),
                profile.country(),
                profile.postalCode()
        );
    }

    // DTO -> Entity
    public Profile toEntity(ProfileDto dto) {
        if (dto == null) return null;

        return new Profile(
                dto.firstName(),
                dto.lastName(),
                dto.phoneNumber(),
                dto.addressLine1(),
                dto.addressLine2(),
                dto.city(),
                dto.state(),
                dto.country(),
                dto.postalCode()
        );
    }

    // List mappings
    public List<ProfileDto> toDtoList(List<Profile> profiles) {
        if (profiles == null) return Collections.emptyList();
        return profiles.stream().map(this::toDto).toList();
    }

    public List<Profile> toEntityList(List<ProfileDto> dtos) {
        if (dtos == null) return Collections.emptyList();
        return dtos.stream().map(this::toEntity).toList();
    }
}

