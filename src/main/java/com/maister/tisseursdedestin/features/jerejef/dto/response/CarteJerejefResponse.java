package com.maister.tisseursdedestin.features.jerejef.dto.response;

import com.maister.tisseursdedestin.features.jerejef.data.entity.CarteJerejef;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CarteJerejefResponse(
        Long id,
        String ecoleNom,
        String ville,
        String classeLabel,
        String enseignantNom,
        Long intervenantId,
        String intervenantNom,
        String intervenantEntreprise,
        String secteur,
        String seanceTitre,
        Long evaluationId,
        Long rencontreId,
        Integer elevesTouches,
        String messageGratitude,
        String motDesEleves,
        String motifPalette,
        LocalDateTime dateEnvoi,
        LocalDateTime createdAt
) {
    public static CarteJerejefResponse from(CarteJerejef c) {
        if (c == null) {
            return null;
        }
        return CarteJerejefResponse.builder()
                .id(c.getId())
                .ecoleNom(c.getEcoleNom())
                .ville(c.getVille())
                .classeLabel(c.getClasseLabel())
                .enseignantNom(c.getEnseignantNom())
                .intervenantId(c.getIntervenantId())
                .intervenantNom(c.getIntervenantNom())
                .intervenantEntreprise(c.getIntervenantEntreprise())
                .secteur(c.getSecteur())
                .seanceTitre(c.getSeanceTitre())
                .evaluationId(c.getEvaluationId())
                .rencontreId(c.getRencontreId())
                .elevesTouches(c.getElevesTouches())
                .messageGratitude(c.getMessageGratitude())
                .motDesEleves(c.getMotDesEleves())
                .motifPalette(c.getMotifPalette())
                .dateEnvoi(c.getDateEnvoi())
                .createdAt(c.getCreatedAt())
                .build();
    }
}
