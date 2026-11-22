package com.maister.tisseursdedestin.features.disponibilite.dto.request;

import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record DisponibiliteRequest(
        @NotNull(message = "La date du créneau est obligatoire")
        LocalDate date,

        @NotNull(message = "L'heure de début est obligatoire")
        LocalTime heureDebut,

        @NotNull(message = "L'heure de fin est obligatoire")
        LocalTime heureFin,

        Integer dureeMinutes,
        String format,
        String intervenantNom,
        String ecoleNom,
        Integer nombreEleves,
        Boolean estPassee,
        Double noteEvaluation,
        String remarqueEvaluation,
        String destinataireRemarque,
        StatutDisponibilite statut
) {}
