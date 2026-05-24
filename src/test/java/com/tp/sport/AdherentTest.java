package com.tp.sport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdherentTest {

    @Test
    @DisplayName("Adherent.depensesTotales — statuts mixtes → seules CONFIRMEES comptent")
    void depensesTotales_mixedStatuts_shouldCountConfirmedOnly() {
        Abonnement abo = new AbonnementBasic("R1", LocalDate.of(2026, 1, 1), 1, 30.0);
        Adherent adherent = new Adherent(1, "Test", abo);

        Seance s = new Seance(1, "Yoga", LocalDateTime.of(2026, 8, 1, 10, 0), 20);
        Reservation confirmee = new Reservation(s);
        confirmee.ajouterPrestation(new Prestation("A", "Option A", 40.0));

        Reservation annulee = new Reservation(s);
        annulee.ajouterPrestation(new Prestation("B", "Option B", 100.0));
        annulee.annuler();

        adherent.getReservations().add(confirmee);
        adherent.getReservations().add(annulee);

        assertEquals(40.0, adherent.depensesTotales(), 1e-9);
    }

    @Test
    @DisplayName("Adherent.reserver — ajoute une réservation liée à la séance")
    void reserver_shouldAppendReservation() {
        Abonnement abo = new AbonnementBasic("R1", LocalDate.of(2026, 1, 1), 1, 30.0);
        Adherent adherent = new Adherent(1, "T", abo);
        Seance seance = new Seance(1, "Spinning", LocalDateTime.of(2026, 9, 1, 9, 0), 12);
        Reservation r = adherent.reserver(seance);
        assertEquals(1, adherent.getReservations().size());
        assertEquals(seance, r.getSeance());
        assertEquals(StatutReservation.CONFIRMEE, r.getStatut());
    }
}
