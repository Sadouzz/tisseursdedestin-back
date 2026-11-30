package com.maister.tisseursdedestin.features.rencontre.dto.request;

import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record RencontreRequest(
        @NotBlank(message = "Le titre de la rencontre est obligatoire")
        String titre,

        @NotNull(message = "La date de la rencontre est obligatoire")
        LocalDate date,

        String dateLabel,

        @NotNull(message = "L'heure de début est obligatoire")
        LocalTime heureDebut,

        String plageHoraire,
        Integer dureeMinutes,
        Integer nombrePlaces,
        @jakarta.validation.constraints.PositiveOrZero Integer nombreFilles,
        @jakarta.validation.constraints.PositiveOrZero Integer nombreGarcons,
        String intervenantNom,
        String organisation,
        String ecoleNom,
        String secteur,
        String format,
        String lieu,
        String lieuCourt,
        String groupe,
        Boolean convocationEnvoyee,
        String rappelTexte,
        String question1,
        String question2,
        String noteStatut,
        Double noteEvaluation,
        StatutRencontre statutValidation
) {}
