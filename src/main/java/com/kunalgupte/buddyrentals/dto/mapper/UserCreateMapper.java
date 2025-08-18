package com.kunalgupte.buddyrentals.dto.mapper;

import com.kunalgupte.buddyrentals.dto.UserCreateDto;
import com.kunalgupte.buddyrentals.entities.User;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class UserCreateMapper {

    private final ProfileMapper profileMapper;

    public UserCreateMapper(ProfileMapper profileMapper) {
        this.profileMapper = profileMapper;
    }

    // DTO -> Entity
    public User toEntity(UserCreateDto dto) {
        if (dto == null) return null;

        User user = new User();
        user.setId(dto.id());
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        user.setRole(dto.role());
        user.setPassword(dto.password());
        user.setProfile(profileMapper.toEntity(dto.profile()));
        return user;
    }

    // Optional: Entity -> DTO
    public UserCreateDto toDto(User user) {
        if (user == null) return null;

        return new UserCreateDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getPassword(),
                profileMapper.toDto(user.getProfile())
        );
    }

    // List mapping
    public List<UserCreateDto> toDtoList(List<User> users) {
        if (users == null) return Collections.emptyList();
        return users.stream().map(this::toDto).toList();
    }

    public List<User> toEntityList(List<UserCreateDto> dtos) {
        if (dtos == null) return Collections.emptyList();
        return dtos.stream().map(this::toEntity).toList();
    }
}

