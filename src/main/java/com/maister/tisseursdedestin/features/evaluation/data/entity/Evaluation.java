package com.maister.tisseursdedestin.features.evaluation.data.entity;

import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "evaluations")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Evaluation extends BaseEntity {

    @Column(name = "eleve_id")
    private Long eleveId;

    @Column(name = "eleve_nom")
    private String eleveNom;

    @Column(name = "rencontre_id")
    private Long rencontreId;

    @Column(name = "disponibilite_id")
    private Long disponibiliteId;

    @Column(name = "seance_titre")
    private String seanceTitre;

    @Column(name = "ecole_nom")
    private String ecoleNom;

    @Column(name = "intervenant_nom")
    private String intervenantNom;

    @Column(name = "auteur_role")
    private String auteurRole;

    private Integer note;

    private Integer clarte;

    @Column(name = "competences_transmises", columnDefinition = "TEXT")
    private String competencesTransmises;

    @Column(name = "competences_non_atteintes", columnDefinition = "TEXT")
    private String competencesNonAtteintes;

    @Column(name = "retour_eleve", columnDefinition = "TEXT")
    private String retourEleve;

    @Column(name = "piste_orientation")
    private String pisteOrientation;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    @Column(name = "date_evaluation", nullable = false)
    @Builder.Default
    private LocalDateTime dateEvaluation = LocalDateTime.now();
}
