package com.maister.tisseursdedestin.features.rencontre.dto.response;

import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Builder
public record RencontreResponse(
        Long id,
        String titre,
        LocalDate date,
        String dateLabel,
        LocalTime heureDebut,
        String plageHoraire,
        Integer dureeMinutes,
        Integer nombrePlaces,
        Integer nombreFilles,
        Integer nombreGarcons,
        String intervenantNom,
        String organisation,
        String ecoleNom,
        String secteur,
        String format,
        String lieu,
        String lieuCourt,
        String groupe,
        boolean convocationEnvoyee,
        String rappelTexte,
        String question1,
        String question2,
        String noteStatut,
        Double noteEvaluation,
        StatutRencontre statutValidation,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static RencontreResponse from(Rencontre r) {
        if (r == null) {
            return null;
        }
        return RencontreResponse.builder()
                .id(r.getId())
                .titre(r.getTitre())
                .date(r.getDate())
                .dateLabel(r.getDateLabel())
                .heureDebut(r.getHeureDebut())
                .plageHoraire(r.getPlageHoraire())
                .dureeMinutes(r.getDureeMinutes())
                .nombrePlaces(r.getNombrePlaces())
                .nombreFilles(r.getNombreFilles())
                .nombreGarcons(r.getNombreGarcons())
                .intervenantNom(r.getIntervenantNom())
                .organisation(r.getOrganisation())
                .ecoleNom(r.getEcoleNom())
                .secteur(r.getSecteur())
                .format(r.getFormat())
                .lieu(r.getLieu())
                .lieuCourt(r.getLieuCourt())
                .groupe(r.getGroupe())
                .convocationEnvoyee(r.isConvocationEnvoyee())
                .rappelTexte(r.getRappelTexte())
                .question1(r.getQuestion1())
                .question2(r.getQuestion2())
                .noteStatut(r.getNoteStatut())
                .noteEvaluation(r.getNoteEvaluation())
                .statutValidation(r.getStatutValidation())
                .createdAt(r.getCreatedAt())
                .updatedAt(r.getUpdatedAt())
                .build();
    }
}
