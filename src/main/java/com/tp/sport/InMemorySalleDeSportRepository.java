package com.tp.sport;

import java.util.ArrayList;
import java.util.List;

public class InMemorySalleDeSportRepository implements SalleDeSportRepository {

    private final List<Adherent> adherents = new ArrayList<>();
    private final List<Seance> seances = new ArrayList<>();

    @Override
    public List<Adherent> getAdherents() {
        return adherents;
    }

    @Override
    public List<Seance> getSeances() {
        return seances;
    }
}
