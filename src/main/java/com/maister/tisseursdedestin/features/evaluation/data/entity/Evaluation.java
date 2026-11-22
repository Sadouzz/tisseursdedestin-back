package com.maister.tisseursdedestin.features.evaluation.data.entity;

import com.maister.tisseursdedestin.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "evaluations")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Evaluation extends BaseEntity {

    private Integer note;

    private Integer clarte;

    @Column(name = "competences_transmises")
    private String competencesTransmises;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    @Column(name = "date_evaluation", nullable = false)
    @Builder.Default
    private LocalDateTime dateEvaluation = LocalDateTime.now();
}
