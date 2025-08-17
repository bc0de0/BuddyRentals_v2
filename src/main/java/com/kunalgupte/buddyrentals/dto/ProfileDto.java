package com.kunalgupte.buddyrentals.dto;

public record ProfileDto(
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
