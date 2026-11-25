package com.maister.tisseursdedestin.features.jerejef.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CarteJerejefRequest(
        @NotBlank(message = "Le nom de l'établissement est requis")
        String ecoleNom,
        String ville,
        @NotBlank(message = "La classe est requise")
        String classeLabel,
        String enseignantNom,
        Long intervenantId,
        @NotBlank(message = "Le nom de l'intervenant est requis")
        String intervenantNom,
        String intervenantEntreprise,
        String secteur,
        String seanceTitre,
        Long evaluationId,
        Long rencontreId,
        Integer elevesTouches,
        @NotBlank(message = "Le message de gratitude est requis")
        String messageGratitude,
        String motDesEleves,
        String motifPalette
) {
}
