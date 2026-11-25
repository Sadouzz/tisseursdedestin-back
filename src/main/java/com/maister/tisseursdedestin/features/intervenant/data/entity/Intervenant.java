package com.maister.tisseursdedestin.features.intervenant.data.entity;

import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "intervenants")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Intervenant extends BaseEntity {

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private String nom;

    private String email;

    private String metier;

    private String entreprise;

    private String secteur;

    private String ville;

    @Column(name = "avatar_url", columnDefinition = "TEXT")
    private String avatarUrl;

    @Column(columnDefinition = "TEXT")
    private String bio;

    /** « Pourquoi je transmets » — La Chaîne de Transmission. */
    @Column(name = "pourquoi_je_transmets", columnDefinition = "TEXT")
    private String pourquoiJeTransmets;

    /** « Qui vous a tendu la main ? » */
    @Column(name = "personne_inspirante")
    private String personneInspirante;

    @Column(name = "competences_declarees", columnDefinition = "TEXT")
    private String competencesDeclarees;

    @Column(name = "objectif_seance", columnDefinition = "TEXT")
    private String objectifSeance;

    @Column(name = "etape1_accroche", columnDefinition = "TEXT")
    private String etape1Accroche;

    @Column(name = "etape2_atelier", columnDefinition = "TEXT")
    private String etape2Atelier;

    @Column(name = "etape3_echange", columnDefinition = "TEXT")
    private String etape3Echange;

    @Column(name = "niveau_cible")
    private String niveauCible;

    @Column(name = "prerequis_logistiques")
    private String prerequisLogistiques;

    @Column(name = "effectif_max")
    private Integer effectifMax;

    @Column(name = "precisions_lycee")
    private String precisionsLycee;

    @Column(name = "fiche_publiee")
    @Builder.Default
    private boolean fichePubliee = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_validation", nullable = false)
    @Builder.Default
    private StatutValidationIntervenant statutValidation = StatutValidationIntervenant.EN_ATTENTE;
}
