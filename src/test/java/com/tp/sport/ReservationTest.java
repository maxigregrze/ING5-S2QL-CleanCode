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
}
