package com.maister.tisseursdedestin.features.demande.dto.response;

import com.maister.tisseursdedestin.features.demande.data.entity.Demande;
import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record DemandeResponse(
        Long id,
        String competenceLibelle,
        String classeOuGroupe,
        Integer nombreEleves,
        LocalDate dateSouhaitee,
        String message,
        StatutDemande statut,
        Long rencontreId,
        String intervenantNom,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static DemandeResponse from(Demande d) {
        if (d == null) {
            return null;
        }
        return DemandeResponse.builder()
                .id(d.getId())
                .competenceLibelle(d.getCompetenceLibelle())
                .classeOuGroupe(d.getClasseOuGroupe())
                .nombreEleves(d.getNombreEleves())
                .dateSouhaitee(d.getDateSouhaitee())
                .message(d.getMessage())
                .statut(d.getStatut())
                .rencontreId(d.getRencontreId())
                .intervenantNom(d.getIntervenantNom())
                .createdAt(d.getCreatedAt())
                .updatedAt(d.getUpdatedAt())
                .build();
    }
}
