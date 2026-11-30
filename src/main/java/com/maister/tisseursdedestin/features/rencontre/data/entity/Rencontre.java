package com.maister.tisseursdedestin.features.rencontre.data.entity;

import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "rencontres")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Rencontre extends BaseEntity {

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "date_label")
    private String dateLabel;

    @Column(name = "heure_debut", nullable = false)
    private LocalTime heureDebut;

    @Column(name = "plage_horaire")
    private String plageHoraire;

    @Column(name = "duree_minutes")
    private Integer dureeMinutes;

    @Column(name = "nombre_places")
    private Integer nombrePlaces;

    /** Participants touchés, ventilés par sexe (renseignés par l'école / après la séance). */
    @Column(name = "nombre_filles")
    private Integer nombreFilles;

    @Column(name = "nombre_garcons")
    private Integer nombreGarcons;

    @Column(name = "intervenant_nom")
    private String intervenantNom;

    private String organisation;

    @Column(name = "ecole_nom")
    private String ecoleNom;

    private String secteur;

    private String format;

    private String lieu;

    @Column(name = "lieu_court")
    private String lieuCourt;

    private String groupe;

    @Column(name = "convocation_envoyee")
    @Builder.Default
    private boolean convocationEnvoyee = false;

    @Column(name = "rappel_texte")
    private String rappelTexte;

    private String question1;

    private String question2;

    @Column(name = "note_statut")
    private String noteStatut;

    @Column(name = "note_evaluation")
    private Double noteEvaluation;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_validation", nullable = false)
    @Builder.Default
    private StatutRencontre statutValidation = StatutRencontre.EN_ATTENTE;
}
