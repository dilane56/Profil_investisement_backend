package com.cbcbourse.profilinvestisement.model;

import com.cbcbourse.profilinvestisement.enums.PartRevenuInvestissable;
import com.cbcbourse.profilinvestisement.enums.TranchePatrimoine;
import com.cbcbourse.profilinvestisement.enums.TrancheRevenuMensuel;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class SituationFinanciere {

    // Quelle est votre tranche de revenu mensuel net ?
    @Enumerated(EnumType.STRING)
    private TrancheRevenuMensuel trancheRevenuMensuel;

    // Quelle est la valeur approximative de votre patrimoine total ?
    @Enumerated(EnumType.STRING)
    private TranchePatrimoine tranchePatrimoine;

    // Quelle part de vos revenus pouvez-vous consacrer à l'investissement ?
    @Enumerated(EnumType.STRING)
    private PartRevenuInvestissable partRevenuInvestissable;

    // Avez-vous des dettes ou engagements financiers significatifs ?
    private Boolean endettementSignificatif;

    // Le montant investi représente-t-il une part importante de votre patrimoine ?
    private Boolean investissementPartImportante;
}
