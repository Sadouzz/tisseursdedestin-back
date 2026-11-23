package com.maister.tisseursdedestin.features.ecole.dto.request;

import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EcoleRequest(
        @NotBlank(message = "Le nom de l'école est obligatoire")
        String nom,

        String typeEtablissement,
        String ville,
        String adresse,
        String niveaux,
        String filieres,
        Integer nombreEleves,
        String nomReferent,
        String fonctionReferent,

        @Email(message = "Format d'email invalide")
        String emailContact,

        String telephone,
        String avatarUrl,
        String origine,
        Boolean notifRappelJ2,
        Boolean notifReponseIntervenant,
        Boolean notifResumeHebdo,
        StatutValidationEcole statutValidation
) {}
