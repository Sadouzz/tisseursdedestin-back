package com.maister.tisseursdedestin.features.competence.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CompetenceRequest(
        @NotBlank(message = "Le libellé de la compétence est obligatoire")
        String libelle,

        String secteur,

        String description
) {}
