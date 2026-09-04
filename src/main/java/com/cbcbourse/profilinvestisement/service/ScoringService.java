package com.cbcbourse.profilinvestisement.service;

import com.cbcbourse.profilinvestisement.enums.ProfilType;
import com.cbcbourse.profilinvestisement.model.ProfilInvestisseur;
import org.springframework.stereotype.Service;

@Service
public class ScoringService {

    // Score max = 5 + 4 + 3 + 4 + 3 = 19 points
    // PRUDENT   : 0  - 6
    // EQUILIBRE : 7  - 11
    // DYNAMIQUE : 12 - 15
    // OFFENSIF  : 16 - 19

    public int calculerScore(ProfilInvestisseur profil) {
        int score = 0;
        score += scoreHorizon(profil);
        score += scoreObjectif(profil);
        score += scoreConnaissance(profil);
        score += scoreReactionPerte(profil);
        score += scoreToleranceRisque(profil);
        return score;
    }

    public ProfilType determinerProfil(int score) {
        if (score <= 6)  return ProfilType.PRUDENT;
        if (score <= 11) return ProfilType.EQUILIBRE;
        if (score <= 15) return ProfilType.DYNAMIQUE;
        return ProfilType.OFFENSIF;
    }

    private int scoreHorizon(ProfilInvestisseur profil) {
        return switch (profil.getHorizon()) {
            case COURT_TERME -> 1;
            case MOYEN_TERME -> 3;
            case LONG_TERME  -> 5;
        };
    }

    private int scoreObjectif(ProfilInvestisseur profil) {
        return switch (profil.getObjectifPrincipal()) {
            case PRESERVATION_CAPITAL -> 1;
            case REVENU_REGULIER      -> 2;
            case CROISSANCE_MODEREE   -> 3;
            case CROISSANCE_ELEVEE    -> 4;
            case SPECULATION          -> 4;
        };
    }

    private int scoreConnaissance(ProfilInvestisseur profil) {
        return switch (profil.getNiveauConnaissance()) {
            case AUCUNE        -> 0;
            case BASIQUE       -> 1;
            case INTERMEDIAIRE -> 2;
            case AVANCE        -> 3;
            case EXPERT        -> 3;
        };
    }

    private int scoreReactionPerte(ProfilInvestisseur profil) {
        return switch (profil.getReactionPerte()) {
            case VENDRE_IMMEDIATEMENT  -> 1;
            case ATTENDRE_RECUPERATION -> 2;
            case INDIFFERENT           -> 3;
            case INVESTIR_DAVANTAGE    -> 4;
        };
    }

    private int scoreToleranceRisque(ProfilInvestisseur profil) {
        return switch (profil.getToleranceRisque()) {
            case FAIBLE  -> 1;
            case MODEREE -> 2;
            case ELEVEE  -> 3;
        };
    }
}
