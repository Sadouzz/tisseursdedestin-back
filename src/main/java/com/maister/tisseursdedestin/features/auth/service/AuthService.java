package com.maister.tisseursdedestin.features.auth.service;

import com.maister.tisseursdedestin.features.auth.dto.request.LoginRequest;
import com.maister.tisseursdedestin.features.auth.dto.request.RefreshTokenRequest;
import com.maister.tisseursdedestin.features.auth.dto.request.RegisterRequest;
import com.maister.tisseursdedestin.features.auth.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
    AuthResponse refreshToken(RefreshTokenRequest request);
}

