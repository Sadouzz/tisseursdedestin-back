package com.maister.tisseursdedestin.features.intervenant.dto.request;

import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record IntervenantBatchRequest(
        @NotBlank(message = "Le nom de l'entreprise est obligatoire")
        String entreprise,

        String secteurParDefaut,
        String villeParDefaut,
        StatutValidationIntervenant statutValidation,

        @NotEmpty(message = "Ajoutez au moins un intervenant")
        List<@Valid IntervenantRequest> intervenants
) {}
