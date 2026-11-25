package com.maister.tisseursdedestin.features.intervenant.dto.response;

import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record IntervenantResponse(
        Long id,
        String prenom,
        String nom,
        String email,
        String metier,
        String entreprise,
        String secteur,
        String ville,
        String avatarUrl,
        String bio,
        String pourquoiJeTransmets,
        String personneInspirante,
        String competencesDeclarees,
        String objectifSeance,
        String etape1Accroche,
        String etape2Atelier,
        String etape3Echange,
        String niveauCible,
        String prerequisLogistiques,
        Integer effectifMax,
        String precisionsLycee,
        boolean fichePubliee,
        StatutValidationIntervenant statutValidation,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static IntervenantResponse from(Intervenant i) {
        if (i == null) {
            return null;
        }
        return IntervenantResponse.builder()
                .id(i.getId())
                .prenom(i.getPrenom())
                .nom(i.getNom())
                .email(i.getEmail())
                .metier(i.getMetier())
                .entreprise(i.getEntreprise())
                .secteur(i.getSecteur())
                .ville(i.getVille())
                .avatarUrl(i.getAvatarUrl())
                .bio(i.getBio())
                .pourquoiJeTransmets(i.getPourquoiJeTransmets())
                .personneInspirante(i.getPersonneInspirante())
                .competencesDeclarees(i.getCompetencesDeclarees())
                .objectifSeance(i.getObjectifSeance())
                .etape1Accroche(i.getEtape1Accroche())
                .etape2Atelier(i.getEtape2Atelier())
                .etape3Echange(i.getEtape3Echange())
                .niveauCible(i.getNiveauCible())
                .prerequisLogistiques(i.getPrerequisLogistiques())
                .effectifMax(i.getEffectifMax())
                .precisionsLycee(i.getPrecisionsLycee())
                .fichePubliee(i.isFichePubliee())
                .statutValidation(i.getStatutValidation())
                .createdAt(i.getCreatedAt())
                .updatedAt(i.getUpdatedAt())
                .build();
    }
}
