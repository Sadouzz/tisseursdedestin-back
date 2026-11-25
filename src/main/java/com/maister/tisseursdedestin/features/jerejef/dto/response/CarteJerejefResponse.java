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
        String intervenantNom,
        String intervenantEntreprise,
        String secteur,
        String seanceTitre,
        Long rencontreId,
        Long evaluationId,
        Integer elevesTouches,
        String messageGratitude,
        String motDesEleves,
        String motifPalette,
        LocalDateTime dateEnvoi,
        LocalDateTime createdAt) {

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
                .intervenantNom(c.getIntervenantNom())
                .intervenantEntreprise(c.getIntervenantEntreprise())
                .secteur(c.getSecteur())
                .seanceTitre(c.getSeanceTitre())
                .rencontreId(c.getRencontreId())
                .evaluationId(c.getEvaluationId())
                .elevesTouches(c.getElevesTouches())
                .messageGratitude(c.getMessageGratitude())
                .motDesEleves(c.getMotDesEleves())
                .motifPalette(c.getMotifPalette())
                .dateEnvoi(c.getDateEnvoi() != null ? c.getDateEnvoi() : c.getCreatedAt())
                .createdAt(c.getCreatedAt())
                .build();
    }
}
