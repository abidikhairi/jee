package com.example.mission.repo;

import com.example.mission.model.Astronaut;

import java.util.List;

public class AstronautRepository {

    private final Jpa jpa;

    public AstronautRepository(Jpa jpa) {
        this.jpa = jpa;
    }

    public List<Astronaut> findAll() {
        return jpa.read(em -> em
                .createQuery("SELECT a FROM Astronaut a ORDER BY a.name", Astronaut.class)
                .getResultList());
    }

    /** One query for astronauts AND their missions: avoids the N+1 problem. */
    public List<Astronaut> findAllWithMissions() {
        return jpa.read(em -> em
                .createQuery("SELECT DISTINCT a FROM Astronaut a LEFT JOIN FETCH a.missions ORDER BY a.name",
                        Astronaut.class)
                .getResultList());
    }

    public void create(String name, String specialty) {
        jpa.write(em -> {
            em.persist(new Astronaut(name, specialty));
            return null;
        });
    }
}
