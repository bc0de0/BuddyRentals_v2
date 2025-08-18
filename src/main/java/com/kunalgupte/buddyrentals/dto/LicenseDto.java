package com.kunalgupte.buddyrentals.dto;

import java.time.LocalDate;

public record LicenseDto(
        String licenseNumber,
        String issuingAuthority,
        LocalDate validFrom,
        LocalDate validTill
) {}
