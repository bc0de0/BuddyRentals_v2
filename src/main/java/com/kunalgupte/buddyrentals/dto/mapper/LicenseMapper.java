package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.LicenseDto;
import com.kunalgupte.buddyrentals.entities.valueobjects.License;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class LicenseMapper {

    // Entity -> DTO
    public LicenseDto toDto(License license) {
        if (license == null) return null;

        // License is a record, so we just construct a new DTO record
        return new LicenseDto(
                license.getLicenseNumber(),
                license.getIssuingAuthority(),
                license.getValidFrom(),
                license.getValidTill()
        );
    }

    // DTO -> Entity
    public License toEntity(LicenseDto dto) {
        if (dto == null) return null;

        // Since License is a record, construct new instance
        return new License(
                dto.licenseNumber(),
                dto.issuingAuthority(),
                dto.validFrom(),
                dto.validTill()
        );
    }

    // List mapping
    public List<LicenseDto> toDtoList(List<License> licenses) {
        if (licenses == null) return Collections.emptyList();
        return licenses.stream().map(this::toDto).toList();
    }

    public List<License> toEntityList(List<LicenseDto> dtos) {
        if (dtos == null) return Collections.emptyList();
        return dtos.stream().map(this::toEntity).toList();
    }
}

