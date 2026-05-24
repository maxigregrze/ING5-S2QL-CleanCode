package com.tp.sport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    @DisplayName("constructeur — repository null → NPE")
    void constructor_nullRepository_shouldThrow() {
        assertThrows(NullPointerException.class, () -> new SalleDeSport(null));
    }

    @Test
    @DisplayName("ajouterSeance — null → aucune séance")
    void ajouterSeance_null_shouldNotAdd() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        salle.ajouterSeance(null);
        assertTrue(salle.getSeances().isEmpty());
    }

    @Test
    @DisplayName("ajouterSeance + seancesDisponibles — cas nominal")
    void ajouterSeance_and_seancesDisponibles_shouldExposeSeances() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        Seance seance = new Seance(1, "Yoga", LocalDateTime.of(2026, 7, 1, 10, 0), 15);
        salle.ajouterSeance(seance);
        List<Seance> dispo = salle.seancesDisponibles();
        assertEquals(1, dispo.size());
        assertEquals("Yoga", dispo.get(0).getNom());
    }

    @Test
    @DisplayName("adherentsAvecSauna — uniquement les abonnements avec sauna")
    void adherentsAvecSauna_shouldFilterByAbonnement() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        Abonnement basic = new AbonnementBasic("B1", LocalDate.of(2026, 1, 1), 1, 30.0);
        Abonnement premium = new AbonnementPremium("P1", LocalDate.of(2026, 1, 1), 1, 50.0, 1);
        assertTrue(salle.ajouterAdherent(new Adherent(1, "Basic", basic)));
        assertTrue(salle.ajouterAdherent(new Adherent(2, "Premium", premium)));
        List<Adherent> avecSauna = salle.adherentsAvecSauna();
        assertEquals(1, avecSauna.size());
        assertEquals(2, avecSauna.get(0).getId());
    }

    @Test
    @DisplayName("adherentsAvecSauna — abonnement null exclu")
    void adherentsAvecSauna_nullAbonnement_shouldExclude() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        assertTrue(salle.ajouterAdherent(new Adherent(9, "SansAbo", null)));
        assertTrue(salle.adherentsAvecSauna().isEmpty());
    }

    @Test
    @DisplayName("toString — contient les effectifs")
    void toString_shouldMentionCounts() {
        SalleDeSport salle = new SalleDeSport(new InMemorySalleDeSportRepository());
        salle.ajouterAdherent(new Adherent(1, "A", new AbonnementBasic("R", LocalDate.of(2026, 1, 1), 1, 10.0)));
        salle.ajouterSeance(new Seance(1, "S", LocalDateTime.of(2026, 1, 1, 12, 0), 5));
        String texte = salle.toString();
        assertTrue(texte.contains("nombre d'adhérents"));
        assertTrue(texte.contains("séances"));
    }
}
