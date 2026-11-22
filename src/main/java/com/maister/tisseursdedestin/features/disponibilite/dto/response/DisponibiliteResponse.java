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
                .statut(d.getStatut())
                .createdAt(d.getCreatedAt())
                .updatedAt(d.getUpdatedAt())
                .build();
    }
}
