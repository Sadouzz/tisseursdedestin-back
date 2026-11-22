package com.maister.tisseursdedestin.features.evaluation.dto.response;

import com.maister.tisseursdedestin.features.evaluation.data.entity.Evaluation;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record EvaluationResponse(
        Long id,
        Integer note,
        Integer clarte,
        String competencesTransmises,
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
                .note(e.getNote())
                .clarte(e.getClarte())
                .competencesTransmises(e.getCompetencesTransmises())
                .contenu(e.getContenu())
                .dateEvaluation(e.getDateEvaluation())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }
}
