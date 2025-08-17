package com.kunalgupte.buddyrentals.entities.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public record Profile(
        String firstName,
        String lastName,
        String phoneNumber,
        String addressLine1,
        String addressLine2,
        String city,
        String state,
        String country,
        String postalCode
) {}

