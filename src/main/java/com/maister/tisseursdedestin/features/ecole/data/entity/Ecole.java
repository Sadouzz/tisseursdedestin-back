package com.maister.tisseursdedestin.features.ecole.data.entity;

import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "ecoles")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Ecole extends BaseEntity {

    @Column(nullable = false)
    private String nom;

    @Column(name = "type_etablissement")
    private String typeEtablissement;

    private String ville;

    private String adresse;

    private String niveaux;

    private String filieres;

    @Column(name = "nombre_eleves")
    private Integer nombreEleves;

    @Column(name = "nom_referent")
    private String nomReferent;

    @Column(name = "fonction_referent")
    private String fonctionReferent;

    @Column(name = "email_contact")
    private String emailContact;

    private String telephone;

    @Column(name = "avatar_url", columnDefinition = "TEXT")
    private String avatarUrl;

    private String origine;

    @Column(name = "notif_rappel_j2")
    @Builder.Default
    private boolean notifRappelJ2 = true;

    @Column(name = "notif_reponse_intervenant")
    @Builder.Default
    private boolean notifReponseIntervenant = true;

    @Column(name = "notif_resume_hebdo")
    @Builder.Default
    private boolean notifResumeHebdo = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_validation", nullable = false)
    @Builder.Default
    private StatutValidationEcole statutValidation = StatutValidationEcole.EN_ATTENTE;

    @Column(name = "invitation_token", unique = true)
    private String invitationToken;

    @Column(name = "invitation_expires_at")
    private LocalDateTime invitationExpiresAt;

    @Column(name = "compte_active", nullable = false, columnDefinition = "boolean default false")
    @Builder.Default
    private boolean compteActive = false;
}
