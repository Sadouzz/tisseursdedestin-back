package com.maister.tisseursdedestin.features.evaluation.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDateTime;

public record EvaluationRequest(
        Long eleveId,
        String eleveNom,
        Long rencontreId,
        Long disponibiliteId,
        String seanceTitre,
        String ecoleNom,
        String intervenantNom,
        String auteurRole,

        @Min(value = 1, message = "La note doit être au minimum 1")
        @Max(value = 5, message = "La note doit être au maximum 5")
        Integer note,

        @Min(value = 1, message = "La clarté doit être au minimum 1")
        @Max(value = 5, message = "La clarté doit être au maximum 5")
        Integer clarte,

        String competencesTransmises,
        String competencesNonAtteintes,
        String retourEleve,
        String pisteOrientation,

        String contenu,

        LocalDateTime dateEvaluation
) {}
