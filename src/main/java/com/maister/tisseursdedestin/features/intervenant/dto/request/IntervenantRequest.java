package com.maister.tisseursdedestin.features.intervenant.dto.request;

import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import jakarta.validation.constraints.NotBlank;

public record IntervenantRequest(
        @NotBlank(message = "Le prénom de l'intervenant est obligatoire")
        String prenom,

        @NotBlank(message = "Le nom de l'intervenant est obligatoire")
        String nom,

        String email,
        String metier,
        String entreprise,
        String secteur,
        String ville,
        String avatarUrl,
        String bio,
        String pourquoiJeTransmets,
        String personneInspirante,
        String competencesDeclarees,
        String objectifSeance,
        String etape1Accroche,
        String etape2Atelier,
        String etape3Echange,
        String niveauCible,
        String prerequisLogistiques,
        Integer effectifMax,
        String precisionsLycee,
        Boolean fichePubliee,
        StatutValidationIntervenant statutValidation
) {}
