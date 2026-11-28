package com.maister.tisseursdedestin.features.fil.data.entity;

import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

/** Publication du fil d'actualité (réalisation, carte Jërëjëf partagée, événement, mise en avant). */
@Entity
@Table(name = "publications")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Publication extends BaseEntity {

    /** REALISATION, JEREJEF, EVENEMENT, SPOTLIGHT */
    @Column(nullable = false)
    private String type;

    @Column(name = "auteur_id")
    private Long auteurId;

    @Column(name = "auteur_nom", nullable = false)
    private String auteurNom;

    /** ECOLE, INTERVENANT, FONDATION, MECENE */
    @Column(name = "auteur_role", nullable = false)
    private String auteurRole;

    @Column(name = "auteur_organisation")
    private String auteurOrganisation;

    @Column(name = "auteur_avatar_url", columnDefinition = "TEXT")
    private String auteurAvatarUrl;

    private String titre;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String contenu;

    @Column(name = "lien_url")
    private String lienUrl;

    @Column(name = "lien_label")
    private String lienLabel;

    /** Événement : date et lieu en texte libre. */
    @Column(name = "evenement_date")
    private String evenementDate;

    @Column(name = "evenement_lieu")
    private String evenementLieu;

    /** Mise en avant d'un intervenant. */
    @Column(name = "intervenant_id")
    private Long intervenantId;

    @Column(name = "intervenant_nom")
    private String intervenantNom;

    @Column(name = "carte_jerejef_id")
    private Long carteJerejefId;

    /** Arbre à palabres partagé depuis une séance (instantané). */
    @Column(name = "arbre_mentor")
    private String arbreMentor;

    @Column(name = "arbre_mentor_org")
    private String arbreMentorOrg;

    @Column(name = "arbre_titre")
    private String arbreTitre;

    @Column(name = "arbre_rendez_vous", columnDefinition = "TEXT")
    private String arbreRendezVous;

    /** JSON : liste des sujets. */
    @Column(name = "arbre_sujets", columnDefinition = "TEXT")
    private String arbreSujets;

    /** JSON : classes du cercle (libellé, initiales, effectif) — jamais de noms d'élèves. */
    @Column(name = "arbre_classes", columnDefinition = "TEXT")
    private String arbreClasses;

    @Builder.Default
    @Column(nullable = false)
    private boolean epingle = false;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "publication_reactions", joinColumns = @JoinColumn(name = "publication_id"))
    @Column(name = "user_id")
    @Builder.Default
    private Set<Long> reactions = new HashSet<>();
}
