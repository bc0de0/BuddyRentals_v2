package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.valueobjects.Profile;

public record CustomerDto(
        Long id,
        String username,
        String email,
        String phone,
        Profile profile
) {}

