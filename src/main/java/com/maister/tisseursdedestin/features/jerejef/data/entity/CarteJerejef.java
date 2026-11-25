package com.maister.tisseursdedestin.features.jerejef.data.entity;

import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "cartes_jerejef")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CarteJerejef extends BaseEntity {

    @Column(name = "ecole_nom", nullable = false)
    private String ecoleNom;

    private String ville;

    @Column(name = "classe_label", nullable = false)
    private String classeLabel;

    @Column(name = "enseignant_nom")
    private String enseignantNom;

    @Column(name = "intervenant_id")
    private Long intervenantId;

    @Column(name = "intervenant_nom", nullable = false)
    private String intervenantNom;

    @Column(name = "intervenant_entreprise")
    private String intervenantEntreprise;

    private String secteur;

    @Column(name = "seance_titre")
    private String seanceTitre;

    @Column(name = "evaluation_id")
    private Long evaluationId;

    @Column(name = "rencontre_id")
    private Long rencontreId;

    @Column(name = "eleves_touches")
    @Builder.Default
    private Integer elevesTouches = 20;

    @Column(name = "message_gratitude", columnDefinition = "TEXT", nullable = false)
    private String messageGratitude;

    @Column(name = "mot_des_eleves", columnDefinition = "TEXT")
    private String motDesEleves;

    @Column(name = "motif_palette")
    @Builder.Default
    private String motifPalette = "terracotta";

    @Column(name = "date_envoi", nullable = false)
    @Builder.Default
    private LocalDateTime dateEnvoi = LocalDateTime.now();
}
