package com.maister.tisseursdedestin.features.fil.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PublicationRequest(
        @NotBlank(message = "Le type est requis")
        String type,
        @Size(max = 160)
        String titre,
        @NotBlank(message = "Le texte de la publication est requis")
        @Size(max = 3000)
        String contenu,
        String lienUrl,
        String lienLabel,
        String evenementDate,
        String evenementLieu,
        Long intervenantId,
        String intervenantNom,
        Long carteJerejefId,
        String arbreMentor,
        String arbreMentorOrg,
        String arbreTitre,
        String arbreRendezVous,
        String arbreSujets,
        String arbreClasses
) {
}
