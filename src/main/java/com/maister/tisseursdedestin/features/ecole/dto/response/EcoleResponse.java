package com.maister.tisseursdedestin.features.ecole.dto.response;

import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record EcoleResponse(
        Long id,
        String nom,
        String typeEtablissement,
        String ville,
        String adresse,
        String niveaux,
        String filieres,
        Integer nombreEleves,
        String nomReferent,
        String fonctionReferent,
        String emailContact,
        String telephone,
        String avatarUrl,
        String origine,
        boolean notifRappelJ2,
        boolean notifReponseIntervenant,
        boolean notifResumeHebdo,
        StatutValidationEcole statutValidation,
        String invitationToken,
        LocalDateTime invitationExpiresAt,
        boolean compteActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static EcoleResponse from(Ecole e) {
        if (e == null) {
            return null;
        }
        return EcoleResponse.builder()
                .id(e.getId())
                .nom(e.getNom())
                .typeEtablissement(e.getTypeEtablissement())
                .ville(e.getVille())
                .adresse(e.getAdresse())
                .niveaux(e.getNiveaux())
                .filieres(e.getFilieres())
                .nombreEleves(e.getNombreEleves())
                .nomReferent(e.getNomReferent())
                .fonctionReferent(e.getFonctionReferent())
                .emailContact(e.getEmailContact())
                .telephone(e.getTelephone())
                .avatarUrl(e.getAvatarUrl())
                .origine(e.getOrigine())
                .notifRappelJ2(e.isNotifRappelJ2())
                .notifReponseIntervenant(e.isNotifReponseIntervenant())
                .notifResumeHebdo(e.isNotifResumeHebdo())
                .statutValidation(e.getStatutValidation())
                .invitationToken(e.getInvitationToken())
                .invitationExpiresAt(e.getInvitationExpiresAt())
                .compteActive(e.isCompteActive())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }
}
