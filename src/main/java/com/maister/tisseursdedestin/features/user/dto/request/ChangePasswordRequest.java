package com.maister.tisseursdedestin.features.user.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequest(
        @NotBlank(message = "L'ancien mot de passe est obligatoire")
        String oldPassword,
        @NotBlank(message = "Le nouveau mot de passe est obligatoire")
        String newPassword
) {}

