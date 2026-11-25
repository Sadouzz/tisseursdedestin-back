package com.maister.tisseursdedestin.features.jerejef.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CarteJerejefRequest(
        @NotBlank(message = "Le nom de l'établissement est obligatoire") String ecoleNom,
        String ville,
        @NotBlank(message = "La classe est obligatoire") String classeLabel,
        String enseignantNom,
        @NotBlank(message = "Le nom de l'intervenant est obligatoire") String intervenantNom,
        String intervenantEntreprise,
        String secteur,
        String seanceTitre,
        Long rencontreId,
        Long evaluationId,
        @Min(value = 0, message = "Le nombre d'élèves touchés ne peut pas être négatif") Integer elevesTouches,
        @NotBlank(message = "Le message de gratitude est obligatoire") String messageGratitude,
        String motDesEleves,
        String motifPalette) {
}
