package com.maister.tisseursdedestin.features.auth.controller;

import com.maister.tisseursdedestin.features.auth.dto.request.LoginRequest;
import com.maister.tisseursdedestin.features.auth.dto.request.RefreshTokenRequest;
import com.maister.tisseursdedestin.features.auth.dto.request.RegisterRequest;
import com.maister.tisseursdedestin.features.auth.dto.response.AuthResponse;
import com.maister.tisseursdedestin.features.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentification", description = "Endpoints d'inscription, connexion et rafraîchissement de token")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Se connecter avec username/email et mot de passe")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @Operation(summary = "Créer un nouveau compte utilisateur (École, Intervenant, Fondation ou Mécène)")
    public ResponseEntity<AuthResponse> register(@RequestBody @Valid RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Rafraîchir le token d'accès JWT")
    public ResponseEntity<AuthResponse> refreshToken(@RequestBody @Valid RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refreshToken(request));
    }
}

