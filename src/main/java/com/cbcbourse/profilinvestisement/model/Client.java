package com.cbcbourse.profilinvestisement.model;

import com.cbcbourse.profilinvestisement.enums.SituationProfessionnelle;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "clients")
@Getter
@Setter
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false, unique = true)
    private String email;

    private String telephone;

    private LocalDate dateNaissance;

    private String nationalite;

    private String adresse;

    @Enumerated(EnumType.STRING)
    private SituationProfessionnelle situationProfessionnelle;

    private String profession;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProfilInvestisseur> profils;
}
