package com.maister.tisseursdedestin.features.user.dto.request;

import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;

public record UserUpdateRequest(
        String phone,
        String firstName,
        String lastName,
        String email,
        String avatarUrl,
        Role role,
        StatutValidation statutValidation
) {}
