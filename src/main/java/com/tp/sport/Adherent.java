package com.tp.sport;

import java.util.ArrayList;
import java.util.List;

public class Adherent {
    private final int id;
    private final String nom;
    private final Abonnement abonnement;
    private final List<Reservation> reservations;

    //Constructeurs
    public Adherent(int id, String nom, Abonnement abonnement) {
        this.id = id;
        this.nom = nom;
        this.abonnement = abonnement;
        this.reservations = new ArrayList<>();
    }
    //Getters
    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public Abonnement getAbonnement() {
        return abonnement;
    }
    public List<Reservation> getReservations() {
        return reservations;
    }

    //Méthodes
    public Reservation reserver(Seance s) {
        Reservation r = new Reservation(s);
        reservations.add(r);
        return r;
    }

    public double depensesTotales() {
        double total=0.0;
        for (Reservation r : reservations) {
            if (r.getStatut() ==StatutReservation.CONFIRMEE) {
                total +=r.coutPrestation();
            }
        }
        return total;
    }
    
    public List<Reservation> reservationsFutures() {
        List<Reservation> futures = new ArrayList<>();
        for (Reservation r : reservations) {
            if
            (r.getSeance().getDateHeure().isAfter(java.time.LocalDateTime.now())) {
                futures.add(r);
            }
        }
        return futures;
    }
    public String toString() {
        return "Adherent:" + "Id:" + id + "Nom" + nom + "Son abonnement" + abonnement + "Nb de reservation" + reservations.size();
    }
}

