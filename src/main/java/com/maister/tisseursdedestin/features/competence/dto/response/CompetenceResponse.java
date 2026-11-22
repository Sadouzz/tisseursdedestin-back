package com.maister.tisseursdedestin.features.competence.dto.response;

import com.maister.tisseursdedestin.features.competence.data.entity.Competence;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CompetenceResponse(
        Long id,
        String libelle,
        String secteur,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static CompetenceResponse from(Competence c) {
        if (c == null) {
            return null;
        }
        return CompetenceResponse.builder()
                .id(c.getId())
                .libelle(c.getLibelle())
                .secteur(c.getSecteur())
                .description(c.getDescription())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .build();
    }
}
