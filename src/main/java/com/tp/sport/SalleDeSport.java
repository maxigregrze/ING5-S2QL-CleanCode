package com.tp.sport;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class SalleDeSport {

    private final SalleDeSportRepository repository;

    public SalleDeSport(SalleDeSportRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public List<Adherent> getAdherents() {
        return repository.getAdherents();
    }

    public List<Seance> getSeances() {
        return repository.getSeances();
    }

    public boolean ajouterAdherent(Adherent a) {
        if (isNullAdherent(a) || hasDuplicateId(a)) {
            return false;
        }
        enregistrerAdherent(a);
        return true;
    }

    private static boolean isNullAdherent(Adherent a) {
        return a == null;
    }

    private boolean hasDuplicateId(Adherent a) {
        return repository.getAdherents().stream().anyMatch(x -> x.getId() == a.getId());
    }

    private void enregistrerAdherent(Adherent a) {
        repository.getAdherents().add(a);
    }

    public void ajouterSeance(Seance s) {
        if (s != null) {
            repository.getSeances().add(s);
        }
    }

    public List<Seance> seancesDisponibles() {
        return repository.getSeances();
    }

    public List<Adherent> adherentsAvecSauna() {
        List<Adherent> resultat = new ArrayList<>();
        for (Adherent a : repository.getAdherents()) {
            if (aSauna(a)) {
                resultat.add(a);
            }
        }
        return resultat;
    }

    private static boolean aSauna(Adherent a) {
        return a.getAbonnement() != null && a.getAbonnement().permetAccesSauna();
    }

    public Optional<Adherent> trouverAdherent(int id) {
        return repository.getAdherents().stream()
                .filter(a -> a.getId() == id)
                .findFirst();
    }

    public Reservation reserver(Seance s) {
        Reservation r = new Reservation(s);
        reservations.add(r);
        return r;
    }

    @Override
    public String toString() {
        return "Salle de sport nombre d'adhérents:" + repository.getAdherents().size()
                + " nombre de séances:" + repository.getSeances().size();
    }
}
