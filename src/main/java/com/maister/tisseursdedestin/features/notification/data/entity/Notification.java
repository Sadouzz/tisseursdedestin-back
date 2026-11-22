package com.maister.tisseursdedestin.features.notification.data.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String roleCible;

    @Column(nullable = false)
    private String titre;

    @Column(length = 1000)
    private String message;

    @Column(length = 40)
    private String categorie;

    @Column(length = 120)
    private String lien;

    @Column(nullable = false)
    @Builder.Default
    private boolean lu = false;

    @Column(nullable = false)
    @Builder.Default
    private LocalDateTime dateCreation = LocalDateTime.now();
}
