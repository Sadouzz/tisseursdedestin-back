package com.maister.tisseursdedestin.features.ecole.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EcoleActivationRequest(
        @NotBlank(message = "Le mot de passe est obligatoire")
        @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
        String password,
        String nom,
        String niveaux,
        String filieres,
        String nomReferent,
        String telephone,
        String emailContact
) {
}
