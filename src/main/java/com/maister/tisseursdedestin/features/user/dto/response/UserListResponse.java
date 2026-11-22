package com.maister.tisseursdedestin.features.user.dto.response;

import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserListResponse(
        Long id,
        String username,
        String firstName,
        String lastName,
        String email,
        String phone,
        String avatarUrl,
        Role role,
        StatutValidation statutValidation,
        boolean enabled,
        LocalDateTime createdAt
) {

    public static UserListResponse from(User u) {
        if (u == null) {
            return null;
        }

        return UserListResponse.builder()
                .id(u.getId())
                .username(u.getUsername())
                .firstName(u.getFirstName())
                .lastName(u.getLastName())
                .email(u.getEmail())
                .phone(u.getPhone())
                .avatarUrl(u.getAvatarUrl())
                .role(u.getRole())
                .statutValidation(u.getStatutValidation())
                .enabled(u.isEnabled())
                .createdAt(u.getCreatedAt())
                .build();
    }
}
