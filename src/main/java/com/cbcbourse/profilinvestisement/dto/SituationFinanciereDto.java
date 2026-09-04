package com.cbcbourse.profilinvestisement.dto;

import com.cbcbourse.profilinvestisement.enums.PartRevenuInvestissable;
import com.cbcbourse.profilinvestisement.enums.TranchePatrimoine;
import com.cbcbourse.profilinvestisement.enums.TrancheRevenuMensuel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SituationFinanciereDto {

    private TrancheRevenuMensuel trancheRevenuMensuel;
    private TranchePatrimoine tranchePatrimoine;
    private PartRevenuInvestissable partRevenuInvestissable;
    private Boolean endettementSignificatif;
    private Boolean investissementPartImportante;
}
