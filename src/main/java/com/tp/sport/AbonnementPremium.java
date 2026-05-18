package com.tp.sport;

import java.time.LocalDate;

public class AbonnementPremium extends Abonnement {
    private static final double TAUX_REMISE_PREMIUM = 0.10;

    private int creditsCoach;

    public AbonnementPremium(String reference, LocalDate dateDebut, int dureeMois, double prixMensuel, int creditsCoach) {
        super(reference, dateDebut, dureeMois, prixMensuel);
        this.creditsCoach = creditsCoach;
    }
    public int creditCoach() {
        return creditsCoach;
    }
    public void setCreditsCoach(int creditsCoach) {
        this.creditsCoach = creditsCoach;
    }
    @Override
    public boolean permetAccesSauna() {
        return true;
    }
    @Override
    public int creditsCoachInclus() {
        return creditsCoach;
    }

    @Override
    public double coutTotal() {
        return super.coutTotal() * (1.0 - TAUX_REMISE_PREMIUM);
    }

}
