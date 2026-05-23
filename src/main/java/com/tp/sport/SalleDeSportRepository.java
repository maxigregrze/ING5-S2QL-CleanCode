package com.tp.sport;

import java.util.List;

public interface SalleDeSportRepository {

    List<Adherent> getAdherents();

    List<Seance> getSeances();
}
