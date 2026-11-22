package com.maister.tisseursdedestin.features.auth.dto.response;

import com.maister.tisseursdedestin.features.user.dto.response.UserListResponse;
import lombok.Builder;

@Builder
public record AuthResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        UserListResponse user
) {}

