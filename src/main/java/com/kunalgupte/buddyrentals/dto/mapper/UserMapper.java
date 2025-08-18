package com.kunalgupte.buddyrentals.mapper;

import com.kunalgupte.buddyrentals.dto.ProfileDto;
import com.kunalgupte.buddyrentals.dto.UserCreateDto;
import com.kunalgupte.buddyrentals.dto.UserDto;
import com.kunalgupte.buddyrentals.entities.User;
import com.kunalgupte.buddyrentals.entities.valueobjects.Profile;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Entity → DTO
    public UserDto toDto(User user) {
        if (user == null) return null;

        ProfileDto profileDto = null;
        if (user.getProfile() != null) {
            profileDto = new ProfileDto(
                    user.getProfile().firstName(),
                    user.getProfile().lastName(),
                    user.getProfile().addressLine1(),
                    user.getProfile().addressLine2(),
                    user.getProfile().city(),
                    user.getProfile().state(),
                    user.getProfile().postalCode(),
                    user.getProfile().country(),
                    user.getProfile().phoneNumber()
            );
        }

        return new UserDto(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getUsername(),
                user.getRole(),
                profileDto
        );
    }

    // DTO → Entity (for creation)
    public static User toEntity(UserDto dto) {
        if (dto == null) return null;

        Profile profile = null;
        if (dto.profile() != null) {
            profile = new Profile(
                    dto.profile().firstName(),
                    dto.profile().lastName(),
                    dto.profile().addressLine1(),
                    dto.profile().addressLine2(),
                    dto.profile().city(),
                    dto.profile().state(),
                    dto.profile().postalCode(),
                    dto.profile().country(),
                    dto.profile().phoneNumber()
            );
        }

        return User.builder()
                .username(dto.username())
                .email(dto.email())
                .password(dto.password()) // hash in service layer
                .role(dto.role())
                .profile(profile)
                .build();
    }

    // Update existing entity from DTO (for PUT/PATCH)
    public static void updateEntity(User user, UserCreateDto dto) {
        if (dto.username() != null) user.setUsername(dto.username());
        if (dto.email() != null) user.setEmail(dto.email());
        if (dto.password() != null) user.setPassword(dto.password()); // hash in service
        if (dto.role() != null) user.setRole(dto.role());

        if (dto.profile() != null) {
            user.setProfile(new Profile(
                    dto.profile().firstName(),
                    dto.profile().lastName(),
                    dto.profile().addressLine1(),
                    dto.profile().addressLine2(),
                    dto.profile().city(),
                    dto.profile().state(),
                    dto.profile().postalCode(),
                    dto.profile().country(),
                    dto.profile().phoneNumber()
            ));
        }
    }
}
