package com.maister.tisseursdedestin.features.accordparental.data.entity;

import com.maister.tisseursdedestin.features.accordparental.data.enums.FormeAccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.StatutAccordParental;
import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "accords_parentaux")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AccordParental extends BaseEntity {

    @Column(name = "eleve_id")
    private Long eleveId;

    @Column(name = "eleve_nom")
    private String eleveNom;

    @Column(name = "eleve_classe")
    private String eleveClasse;

    @Column(name = "ecole_nom")
    private String ecoleNom;

    @Column(name = "nom_parent")
    private String nomParent;

    @Column(name = "telephone_parent")
    private String telephoneParent;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatutAccordParental statut = StatutAccordParental.NON_RECUEILLI;

    @Enumerated(EnumType.STRING)
    private FormeAccordParental forme;

    @Column(name = "document_url", columnDefinition = "TEXT")
    private String documentUrl;

    @Column(name = "sign_token", unique = true)
    private String signToken;

    @Column(name = "commentaire", columnDefinition = "TEXT")
    private String commentaire;

    @Column(name = "date_recueil")
    private LocalDateTime dateRecueil;
}
