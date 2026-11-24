package com.maister.tisseursdedestin.features.eleve.data.entity;

import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "eleves")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Eleve extends BaseEntity {

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private String nom;

    private String classe;

    private String filiere;

    private String telephone;

    @Column(name = "email_parent")
    private String emailParent;

    @Column(name = "email_eleve")
    private String emailEleve;

    @Column(name = "est_mineur", nullable = false, columnDefinition = "boolean default true")
    @Builder.Default
    private boolean estMineur = true;

    @Column(name = "consentement_ok", nullable = false)
    @Builder.Default
    private boolean consentementOk = false;

    @Column(name = "statut_seance")
    @Builder.Default
    private String statutSeance = "none";

    @Column(name = "presence_label")
    @Builder.Default
    private String presenceLabel = "Aucune séance encore";

    @Column(name = "prochaine_seance_date")
    private String prochaineSeanceDate;

    @Column(name = "prochaine_seance_metier")
    private String prochaineSeanceMetier;

    @Column(name = "prochaine_seance_format")
    private String prochaineSeanceFormat;

    @Column(name = "convocation_envoyee")
    @Builder.Default
    private boolean convocationEnvoyee = false;

    @Column(name = "motif_statut")
    private String motifStatut;

    @Column(name = "bilan_note")
    private Integer bilanNote;

    @Column(name = "bilan_seance")
    private String bilanSeance;

    @Column(name = "bilan_mentor", columnDefinition = "TEXT")
    private String bilanMentor;

    @Column(name = "bilan_eleve", columnDefinition = "TEXT")
    private String bilanEleve;

    @Column(name = "bilan_piste")
    private String bilanPiste;

    @Column(name = "bilan_court")
    private String bilanCourt;
}
