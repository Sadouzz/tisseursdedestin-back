package com.maister.tisseursdedestin.features.notification.dto.request;

import jakarta.validation.constraints.NotBlank;

public record NotificationRequest(
        @NotBlank(message = "Le rôle cible est obligatoire")
        String roleCible,
        @NotBlank(message = "Le titre est obligatoire")
        String titre,
        String message,
        String categorie,
        String lien
) {
}
