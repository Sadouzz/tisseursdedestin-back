package com.maister.tisseursdedestin.features.disponibilite.data.entity;

import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "disponibilites")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Disponibilite extends BaseEntity {

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "heure_debut", nullable = false)
    private LocalTime heureDebut;

    @Column(name = "heure_fin", nullable = false)
    private LocalTime heureFin;

    @Column(name = "duree_minutes")
    private Integer dureeMinutes;

    @Builder.Default
    private String format = "Présentiel";

    @Column(name = "intervenant_nom")
    private String intervenantNom;

    @Column(name = "ecole_nom")
    private String ecoleNom;

    @Column(name = "nombre_eleves")
    private Integer nombreEleves;

    @Column(name = "est_passee")
    @Builder.Default
    private boolean estPassee = false;

    @Column(name = "note_evaluation")
    private Double noteEvaluation;

    @Column(name = "remarque_evaluation", columnDefinition = "TEXT")
    private String remarqueEvaluation;

    @Column(name = "destinataire_remarque")
    private String destinataireRemarque;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatutDisponibilite statut = StatutDisponibilite.LIBRE;
}
