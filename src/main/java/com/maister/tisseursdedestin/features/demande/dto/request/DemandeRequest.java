package com.maister.tisseursdedestin.features.demande.dto.request;

import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record DemandeRequest(
        @NotBlank(message = "La compétence demandée est obligatoire")
        String competenceLibelle,

        @NotBlank(message = "La classe ou le groupe est obligatoire")
        String classeOuGroupe,

        @Positive(message = "Le nombre d'élèves doit être positif")
        Integer nombreEleves,

        LocalDate dateSouhaitee,

        String message,

        StatutDemande statut,

        Long rencontreId,

        String intervenantNom
) {}
