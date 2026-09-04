package com.cbcbourse.profilinvestisement.dto.profilinvestiseur;

import com.cbcbourse.profilinvestisement.dto.SituationFinanciereDto;
import com.cbcbourse.profilinvestisement.dto.client.ClientResponse;
import com.cbcbourse.profilinvestisement.enums.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ProfilInvestisseurResponse {

    private Long id;
    private ClientResponse client;
    private SituationFinanciereDto situationFinanciere;
    private NiveauConnaissance niveauConnaissance;
    private Integer anneesExperience;
    private Boolean experienceBoursiere;
    private Boolean experienceFonds;
    private Boolean experienceObligations;
    private Boolean experienceImmobilier;
    private ObjectifInvestissement objectifPrincipal;
    private HorizonInvestissement horizon;
    private ToleranceRisque toleranceRisque;
    private ReactionPerte reactionPerte;
    private ProfilType profilResultat;
    private Integer scoreTotal;
    private LocalDateTime dateCreation;
    private LocalDateTime dateMiseAJour;
}
