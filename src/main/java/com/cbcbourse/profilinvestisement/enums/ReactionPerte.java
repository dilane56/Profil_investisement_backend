package com.cbcbourse.profilinvestisement.enums;

public enum ReactionPerte {
    VENDRE_IMMEDIATEMENT,       // Vendre pour éviter d'autres pertes
    ATTENDRE_RECUPERATION,      // Attendre que le marché remonte
    INVESTIR_DAVANTAGE,         // Profiter de la baisse pour acheter plus
    INDIFFERENT                 // Pas de réaction particulière
}
