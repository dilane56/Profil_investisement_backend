package com.cbcbourse.profilinvestisement.dto.client;

import com.cbcbourse.profilinvestisement.enums.SituationProfessionnelle;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ClientResponse {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private LocalDate dateNaissance;
    private String nationalite;
    private String adresse;
    private SituationProfessionnelle situationProfessionnelle;
    private String profession;
}
