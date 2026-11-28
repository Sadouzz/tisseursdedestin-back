package com.maister.tisseursdedestin.features.fil.dto.response;

import com.maister.tisseursdedestin.features.fil.data.entity.Publication;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record PublicationResponse(
        Long id,
        String type,
        Long auteurId,
        String auteurNom,
        String auteurRole,
        String auteurOrganisation,
        String auteurAvatarUrl,
        String titre,
        String contenu,
        String lienUrl,
        String lienLabel,
        String evenementDate,
        String evenementLieu,
        Long intervenantId,
        String intervenantNom,
        Long carteJerejefId,
        String arbreMentor,
        String arbreMentorOrg,
        String arbreTitre,
        String arbreRendezVous,
        String arbreSujets,
        String arbreClasses,
        boolean epingle,
        int reactionsCount,
        boolean reactedByMe,
        boolean editable,
        LocalDateTime createdAt
) {
    public static PublicationResponse from(Publication p, Long viewerId, boolean viewerIsFondation) {
        boolean mine = viewerId != null && viewerId.equals(p.getAuteurId());
        return PublicationResponse.builder()
                .id(p.getId())
                .type(p.getType())
                .auteurId(p.getAuteurId())
                .auteurNom(p.getAuteurNom())
                .auteurRole(p.getAuteurRole())
                .auteurOrganisation(p.getAuteurOrganisation())
                .auteurAvatarUrl(p.getAuteurAvatarUrl())
                .titre(p.getTitre())
                .contenu(p.getContenu())
                .lienUrl(p.getLienUrl())
                .lienLabel(p.getLienLabel())
                .evenementDate(p.getEvenementDate())
                .evenementLieu(p.getEvenementLieu())
                .intervenantId(p.getIntervenantId())
                .intervenantNom(p.getIntervenantNom())
                .carteJerejefId(p.getCarteJerejefId())
                .arbreMentor(p.getArbreMentor())
                .arbreMentorOrg(p.getArbreMentorOrg())
                .arbreTitre(p.getArbreTitre())
                .arbreRendezVous(p.getArbreRendezVous())
                .arbreSujets(p.getArbreSujets())
                .arbreClasses(p.getArbreClasses())
                .epingle(p.isEpingle())
                .reactionsCount(p.getReactions().size())
                .reactedByMe(viewerId != null && p.getReactions().contains(viewerId))
                .editable(mine || viewerIsFondation)
                .createdAt(p.getCreatedAt())
                .build();
    }
}
