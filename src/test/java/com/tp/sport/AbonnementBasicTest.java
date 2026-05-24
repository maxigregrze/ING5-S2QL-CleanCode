package com.tp.sport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class AbonnementBasicTest {

    @Test
    @DisplayName("AbonnementBasic — pas d'accès sauna")
    void permetAccesSauna_shouldBeFalse() {
        AbonnementBasic basic = new AbonnementBasic("B1", LocalDate.of(2026, 1, 1), 6, 25.0);
        assertFalse(basic.permetAccesSauna());
    }

    @Test
    @DisplayName("AbonnementBasic — coutTotal = prixMensuel × durée")
    void coutTotal_shouldMultiply() {
        AbonnementBasic basic = new AbonnementBasic("B1", LocalDate.of(2026, 1, 1), 4, 30.0);
        assertEquals(120.0, basic.coutTotal(), 1e-9);
    }

    @Test
    @DisplayName("Abonnement — dateFin = début + durée en mois")
    void dateFin_shouldAddMonths() {
        AbonnementBasic basic = new AbonnementBasic("B1", LocalDate.of(2026, 1, 15), 2, 20.0);
        assertEquals(LocalDate.of(2026, 3, 15), basic.dateFin());
    }

    @Test
    @DisplayName("AbonnementBasic — pas de crédit coach")
    void creditsCoachInclus_shouldBeZero() {
        AbonnementBasic basic = new AbonnementBasic("B1", LocalDate.of(2026, 1, 1), 1, 20.0);
        assertEquals(0, basic.creditsCoachInclus());
    }
}
