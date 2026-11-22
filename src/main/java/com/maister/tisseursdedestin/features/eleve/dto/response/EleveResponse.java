package com.maister.tisseursdedestin.features.eleve.dto.response;

import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record EleveResponse(
        Long id,
        String prenom,
        String nom,
        String classe,
        String filiere,
        String telephone,
        String emailParent,
        String emailEleve,
        boolean estMineur,
        boolean consentementOk,
        String statutSeance,
        String presenceLabel,
        String prochaineSeanceDate,
        String prochaineSeanceMetier,
        String prochaineSeanceFormat,
        boolean convocationEnvoyee,
        String motifStatut,
        Integer bilanNote,
        String bilanSeance,
        String bilanMentor,
        String bilanEleve,
        String bilanPiste,
        String bilanCourt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static EleveResponse from(Eleve e) {
        if (e == null) {
            return null;
        }
        return EleveResponse.builder()
                .id(e.getId())
                .prenom(e.getPrenom())
                .nom(e.getNom())
                .classe(e.getClasse())
                .filiere(e.getFiliere())
                .telephone(e.getTelephone())
                .emailParent(e.getEmailParent())
                .emailEleve(e.getEmailEleve())
                .estMineur(e.isEstMineur())
                .consentementOk(e.isConsentementOk())
                .statutSeance(e.getStatutSeance())
                .presenceLabel(e.getPresenceLabel())
                .prochaineSeanceDate(e.getProchaineSeanceDate())
                .prochaineSeanceMetier(e.getProchaineSeanceMetier())
                .prochaineSeanceFormat(e.getProchaineSeanceFormat())
                .convocationEnvoyee(e.isConvocationEnvoyee())
                .motifStatut(e.getMotifStatut())
                .bilanNote(e.getBilanNote())
                .bilanSeance(e.getBilanSeance())
                .bilanMentor(e.getBilanMentor())
                .bilanEleve(e.getBilanEleve())
                .bilanPiste(e.getBilanPiste())
                .bilanCourt(e.getBilanCourt())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }
}
