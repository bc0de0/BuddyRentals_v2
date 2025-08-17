package com.kunalgupte.buddyrentals.dto;

import com.kunalgupte.buddyrentals.entities.enums.Role;

public record UserCreateDto(
        Long id,
        String username,
        String email,
        Role role,
        String password,
        ProfileDto profile
) {}
