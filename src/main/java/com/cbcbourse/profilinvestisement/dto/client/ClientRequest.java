package com.cbcbourse.profilinvestisement.dto.client;

import com.cbcbourse.profilinvestisement.enums.SituationProfessionnelle;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ClientRequest {

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @NotBlank
    @Email
    private String email;

    private String telephone;

    @NotNull
    private LocalDate dateNaissance;

    private String nationalite;

    private String adresse;

    private SituationProfessionnelle situationProfessionnelle;

    private String profession;
}
