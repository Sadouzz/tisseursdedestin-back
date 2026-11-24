package com.maister.tisseursdedestin.features.accordparental.dto.response;

import com.maister.tisseursdedestin.features.accordparental.data.entity.AccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.FormeAccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.StatutAccordParental;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record AccordParentalResponse(
        Long id,
        Long eleveId,
        String eleveNom,
        String eleveClasse,
        String ecoleNom,
        String nomParent,
        String telephoneParent,
        StatutAccordParental statut,
        FormeAccordParental forme,
        String documentUrl,
        String signToken,
        String commentaire,
        LocalDateTime dateRecueil,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static AccordParentalResponse from(AccordParental a) {
        if (a == null) {
            return null;
        }
        return AccordParentalResponse.builder()
                .id(a.getId())
                .eleveId(a.getEleveId())
                .eleveNom(a.getEleveNom())
                .eleveClasse(a.getEleveClasse())
                .ecoleNom(a.getEcoleNom())
                .nomParent(a.getNomParent())
                .telephoneParent(a.getTelephoneParent())
                .statut(a.getStatut())
                .forme(a.getForme())
                .documentUrl(a.getDocumentUrl())
                .signToken(a.getSignToken())
                .commentaire(a.getCommentaire())
                .dateRecueil(a.getDateRecueil())
                .createdAt(a.getCreatedAt())
                .updatedAt(a.getUpdatedAt())
                .build();
    }
}
