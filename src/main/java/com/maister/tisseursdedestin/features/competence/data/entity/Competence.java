package com.maister.tisseursdedestin.features.competence.data.entity;

import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "competences")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Competence extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String libelle;

    private String secteur;

    @Column(columnDefinition = "TEXT")
    private String description;
}
