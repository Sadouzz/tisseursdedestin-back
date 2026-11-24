package com.maister.tisseursdedestin.features.evaluation.dto.response;

import com.maister.tisseursdedestin.features.evaluation.data.entity.Evaluation;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record EvaluationResponse(
        Long id,
        Long eleveId,
        String eleveNom,
        Long rencontreId,
        Long disponibiliteId,
        String seanceTitre,
        String ecoleNom,
        String intervenantNom,
        String auteurRole,
        Integer note,
        Integer clarte,
        String competencesTransmises,
        String competencesNonAtteintes,
        String retourEleve,
        String pisteOrientation,
        String contenu,
        LocalDateTime dateEvaluation,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static EvaluationResponse from(Evaluation e) {
        if (e == null) {
            return null;
        }
        return EvaluationResponse.builder()
                .id(e.getId())
                .eleveId(e.getEleveId())
                .eleveNom(e.getEleveNom())
                .rencontreId(e.getRencontreId())
                .disponibiliteId(e.getDisponibiliteId())
                .seanceTitre(e.getSeanceTitre())
                .ecoleNom(e.getEcoleNom())
                .intervenantNom(e.getIntervenantNom())
                .auteurRole(e.getAuteurRole())
                .note(e.getNote())
                .clarte(e.getClarte())
                .competencesTransmises(e.getCompetencesTransmises())
                .competencesNonAtteintes(e.getCompetencesNonAtteintes())
                .retourEleve(e.getRetourEleve())
                .pisteOrientation(e.getPisteOrientation())
                .contenu(e.getContenu())
                .dateEvaluation(e.getDateEvaluation())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }
}
