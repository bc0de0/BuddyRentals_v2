package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.enums.Role;

public record UserDto(
        Long id,
        String username,
        String email,
        Role role,
        ProfileDto profile
) {}

