package com.cbcbourse.profilinvestisement.dto.profilinvestiseur;

import com.cbcbourse.profilinvestisement.dto.SituationFinanciereDto;
import com.cbcbourse.profilinvestisement.enums.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfilInvestisseurRequest {

    @NotNull
    private Long clientId;

    @Valid
    @NotNull
    private SituationFinanciereDto situationFinanciere;

    @NotNull
    private NiveauConnaissance niveauConnaissance;

    private Integer anneesExperience;

    private Boolean experienceBoursiere;
    private Boolean experienceFonds;
    private Boolean experienceObligations;
    private Boolean experienceImmobilier;

    @NotNull
    private ObjectifInvestissement objectifPrincipal;

    @NotNull
    private HorizonInvestissement horizon;

    @NotNull
    private ToleranceRisque toleranceRisque;

    @NotNull
    private ReactionPerte reactionPerte;
}
