package com.kunalgupte.buddyrentals.entities.valueobjects;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.time.LocalDate;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class License {
    private String licenseNumber;
    private String issuingAuthority;
    private LocalDate validFrom;
    private LocalDate validTill;
}

