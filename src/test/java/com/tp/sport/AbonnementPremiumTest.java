package com.tp.sport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbonnementPremiumTest {

    @Test
    @DisplayName("AbonnementPremium.coutTotal — remise 10 % sur le total de base")
    void coutTotal_shouldApplyPremiumDiscount() {
        AbonnementPremium premium = new AbonnementPremium(
                "PREM-1",
                LocalDate.of(2026, 1, 1),
                3,
                100.0,
                2);
        assertEquals(270.0, premium.coutTotal(), 1e-9);
    }
}
