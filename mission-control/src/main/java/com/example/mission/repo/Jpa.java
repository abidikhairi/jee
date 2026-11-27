package com.example.mission.repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.function.Function;

/**
 * One EntityManagerFactory per application (expensive, thread-safe),
 * one EntityManager per unit of work (cheap, NOT thread-safe).
 */
public final class Jpa {

    private final EntityManagerFactory factory;

    public Jpa(EntityManagerFactory factory) {
        this.factory = factory;
    }

    /** Runs read-only work with a fresh EntityManager, then closes it. */
    public <T> T read(Function<EntityManager, T> work) {
        try (EntityManager em = factory.createEntityManager()) {
            return work.apply(em);
        }
    }

    /** Runs work inside a transaction: commit on success, rollback on failure. */
    public <T> T write(Function<EntityManager, T> work) {
        // JPA 3.2: callInTransaction does begin / commit / rollback / close for us
        return factory.callInTransaction(work);
    }
}
