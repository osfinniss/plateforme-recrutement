package com.recrutement.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "candidatures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "candidat_id", nullable = false)
    private User candidat;

    @ManyToOne
    @JoinColumn(name = "offre_id", nullable = false)
    private Offre offre;

    @Column(nullable = false)
    private String statut;

    @Column(nullable = false)
    private LocalDateTime dateCandidature;

    @PrePersist
    public void prePersist() {
        dateCandidature = LocalDateTime.now();

        if (statut == null) {
            statut = "EN_ATTENTE";
        }
    }
}