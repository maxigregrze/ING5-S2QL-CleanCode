package com.tp.sport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SalleDeSportTest {

    @Test
    @DisplayName("ajouterAdherent — cas nominal (adhérent valide)")
    void ajouterAdherent_valid_shouldReturnTrue() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        Abonnement abo = new AbonnementBasic("R-1", LocalDate.of(2026, 1, 1), 1, 40.0);
        Adherent adherent = new Adherent(1, "Dupont", abo);
        assertTrue(salle.ajouterAdherent(adherent));
    }

    @Test
    @DisplayName("ajouterAdherent — adhérent null → false")
    void ajouterAdherent_null_shouldReturnFalse() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        assertFalse(salle.ajouterAdherent(null));
    }

    @Test
    @DisplayName("ajouterAdherent — id doublon → false")
    void ajouterAdherent_duplicateId_shouldReturnFalse() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        Abonnement abo1 = new AbonnementBasic("R-1", LocalDate.of(2026, 1, 1), 1, 40.0);
        Abonnement abo2 = new AbonnementBasic("R-2", LocalDate.of(2026, 1, 1), 1, 45.0);
        assertTrue(salle.ajouterAdherent(new Adherent(1, "Dupont", abo1)));
        assertFalse(salle.ajouterAdherent(new Adherent(1, "Martin", abo2)));
    }

    @Test
    @DisplayName("trouverAdherent — adhérent existant")
    void trouverAdherent_existing_shouldReturnAdherent() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        Abonnement abo = new AbonnementBasic("R-42", LocalDate.of(2026, 1, 1), 1, 40.0);
        Adherent a = new Adherent(42, "Curie", abo);
        assertTrue(salle.ajouterAdherent(a));
        var found = salle.trouverAdherent(42);
        assertTrue(found.isPresent());
        assertEquals("Curie", found.get().getNom());
    }

    @Test
    @DisplayName("trouverAdherent — adhérent inexistant → Optional vide")
    void trouverAdherent_missing_shouldReturnEmpty() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        assertTrue(salle.trouverAdherent(999).isEmpty());
    }
}
