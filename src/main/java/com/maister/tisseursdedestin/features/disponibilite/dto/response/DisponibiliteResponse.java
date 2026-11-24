package com.maister.tisseursdedestin.features.disponibilite.dto.response;

import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Builder
public record DisponibiliteResponse(
        Long id,
        LocalDate date,
        LocalTime heureDebut,
        LocalTime heureFin,
        Integer dureeMinutes,
        String format,
        String intervenantNom,
        String ecoleNom,
        Integer nombreEleves,
        boolean estPassee,
        Double noteEvaluation,
        String remarqueEvaluation,
        String destinataireRemarque,
        String titreMasterclass,
        String secteur,
        String competencesVisees,
        String objectifMasterclass,
        String etape1Accroche,
        String etape2Atelier,
        String etape3Echange,
        String niveauCible,
        Integer effectifMax,
        String prerequisLogistiques,
        String lienVisioOuLieu,
        boolean estPreparee,
        StatutDisponibilite statut,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static DisponibiliteResponse from(Disponibilite d) {
        if (d == null) {
            return null;
        }
        return DisponibiliteResponse.builder()
                .id(d.getId())
                .date(d.getDate())
                .heureDebut(d.getHeureDebut())
                .heureFin(d.getHeureFin())
                .dureeMinutes(d.getDureeMinutes())
                .format(d.getFormat())
                .intervenantNom(d.getIntervenantNom())
                .ecoleNom(d.getEcoleNom())
                .nombreEleves(d.getNombreEleves())
                .estPassee(d.isEstPassee())
                .noteEvaluation(d.getNoteEvaluation())
                .remarqueEvaluation(d.getRemarqueEvaluation())
                .destinataireRemarque(d.getDestinataireRemarque())
                .titreMasterclass(d.getTitreMasterclass())
                .secteur(d.getSecteur())
                .competencesVisees(d.getCompetencesVisees())
                .objectifMasterclass(d.getObjectifMasterclass())
                .etape1Accroche(d.getEtape1Accroche())
                .etape2Atelier(d.getEtape2Atelier())
                .etape3Echange(d.getEtape3Echange())
                .niveauCible(d.getNiveauCible())
                .effectifMax(d.getEffectifMax())
                .prerequisLogistiques(d.getPrerequisLogistiques())
                .lienVisioOuLieu(d.getLienVisioOuLieu())
                .estPreparee(d.isEstPreparee())
                .statut(d.getStatut())
                .createdAt(d.getCreatedAt())
                .updatedAt(d.getUpdatedAt())
                .build();
    }
}
