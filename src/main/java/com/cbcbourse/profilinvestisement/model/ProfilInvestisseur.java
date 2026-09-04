package com.cbcbourse.profilinvestisement.model;

import com.cbcbourse.profilinvestisement.enums.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "profils_investisseurs")
@Getter
@Setter
public class ProfilInvestisseur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    // --- Situation financière ---
    @Embedded
    private SituationFinanciere situationFinanciere;

    // --- Connaissances & expérience ---
    @Enumerated(EnumType.STRING)
    private NiveauConnaissance niveauConnaissance;

    // Années d'expérience en investissement
    private Integer anneesExperience;

    // A déjà investi en bourse / fonds / obligations ?
    private Boolean experienceBoursiere;
    private Boolean experienceFonds;
    private Boolean experienceObligations;
    private Boolean experienceImmobilier;

    // --- Objectifs ---
    @Enumerated(EnumType.STRING)
    private ObjectifInvestissement objectifPrincipal;

    @Enumerated(EnumType.STRING)
    private HorizonInvestissement horizon;

    // --- Tolérance au risque ---
    @Enumerated(EnumType.STRING)
    private ToleranceRisque toleranceRisque;

    // Réaction face à une perte de 20% du portefeuille
    @Enumerated(EnumType.STRING)
    @Column(name = "reaction_perte")
    private ReactionPerte reactionPerte;

    // --- Résultat calculé ---
    @Enumerated(EnumType.STRING)
    private ProfilType profilResultat;

    // Score total calculé à partir des réponses
    private Integer scoreTotal;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    private LocalDateTime dateMiseAJour;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
        dateMiseAJour = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateMiseAJour = LocalDateTime.now();
    }
}
