package com.maister.tisseursdedestin.features.eleve.dto.request;

import jakarta.validation.constraints.NotBlank;

public record EleveRequest(
        @NotBlank(message = "Le prénom de l'élève est obligatoire")
        String prenom,

        @NotBlank(message = "Le nom de l'élève est obligatoire")
        String nom,

        String classe,
        String filiere,
        String telephone,
        String emailParent,
        String emailEleve,
        Boolean estMineur,
        Boolean consentementOk,
        String statutSeance,
        String presenceLabel,
        String prochaineSeanceDate,
        String prochaineSeanceMetier,
        String prochaineSeanceFormat,
        Boolean convocationEnvoyee,
        String motifStatut,
        Integer bilanNote,
        String bilanSeance,
        String bilanMentor,
        String bilanEleve,
        String bilanPiste,
        String bilanCourt
) {}
