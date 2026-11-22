package com.maister.tisseursdedestin.features.demande.data.entity;

import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "demandes")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Demande extends BaseEntity {

    @Column(name = "competence_libelle", nullable = false)
    private String competenceLibelle;

    @Column(name = "classe_ou_groupe", nullable = false)
    private String classeOuGroupe;

    @Column(name = "nombre_eleves")
    private Integer nombreEleves;

    @Column(name = "date_souhaitee")
    private LocalDate dateSouhaitee;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatutDemande statut = StatutDemande.EN_ATTENTE;
}
