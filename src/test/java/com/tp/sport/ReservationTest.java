package com.tp.sport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservationTest {

    private static Seance seance() {
        return new Seance(1, "BodyPump", LocalDateTime.of(2026, 6, 1, 18, 0), 12);
    }

    @Test
    @DisplayName("Reservation.coutPrestation — 0 prestation → 0.0")
    void coutPrestation_zeroPrestations_shouldBeZero() {
        Reservation r = new Reservation(seance());
        assertEquals(0.0, r.coutPrestation(), 1e-9);
    }

    @Test
    @DisplayName("Reservation.coutPrestation — 2 prestations → somme correcte")
    void coutPrestation_twoPrestations_shouldSumPrices() {
        Reservation r = new Reservation(seance());
        r.ajouterPrestation(new Prestation("S1", "Sauna", 5.5));
        r.ajouterPrestation(new Prestation("C1", "Coach", 12.25));
        assertEquals(17.75, r.coutPrestation(), 1e-9);
    }

    @Test
    @DisplayName("Reservation.annuler → statut ANNULEE")
    void annuler_shouldSetStatutAnnulee() {
        Reservation r = new Reservation(seance());
        r.annuler();
        assertEquals(StatutReservation.ANNULEE, r.getStatut());
    }
}
