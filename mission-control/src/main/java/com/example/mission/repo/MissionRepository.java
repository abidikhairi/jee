package com.example.mission.repo;

import com.example.mission.model.Astronaut;
import com.example.mission.model.Mission;
import com.example.mission.model.MissionStatus;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MissionRepository {

    private final Jpa jpa;

    public MissionRepository(Jpa jpa) {
        this.jpa = jpa;
    }

    /**
     * JOIN FETCH loads the crew in the same query. Without it, the JSP would touch a lazy
     * collection after the EntityManager is closed (LazyInitializationException).
     */
    public List<Mission> search(MissionStatus status, String text) {
        String pattern = "%" + (text == null ? "" : text.strip().toLowerCase()) + "%";
        return jpa.read(em -> {
            String jpql = "SELECT DISTINCT m FROM Mission m LEFT JOIN FETCH m.crew "
                    + "WHERE (LOWER(m.codeName) LIKE :q OR LOWER(m.destination) LIKE :q) "
                    + (status == null ? "" : "AND m.status = :status ")
                    + "ORDER BY m.launchDate DESC";
            var query = em.createQuery(jpql, Mission.class).setParameter("q", pattern);
            if (status != null) {
                query.setParameter("status", status);
            }
            return query.getResultList();
        });
    }

    /** Aggregation with the named query declared on the entity. Every status is present, even at 0. */
    public Map<String, Long> countByStatus() {
        return jpa.read(em -> {
            Map<MissionStatus, Long> counts = new EnumMap<>(MissionStatus.class);
            em.createNamedQuery("Mission.countByStatus", Object[].class)
                    .getResultList()
                    .forEach(row -> counts.put((MissionStatus) row[0], (Long) row[1]));

            Map<String, Long> result = new LinkedHashMap<>();
            for (MissionStatus s : MissionStatus.values()) {
                result.put(s.name(), counts.getOrDefault(s, 0L));
            }
            return result;
        });
    }

    /** Loads a mission with everything the detail page displays. */
    public Optional<Mission> findDetails(long id) {
        return jpa.read(em -> {
            Mission mission = em.find(Mission.class, id);
            if (mission != null) {
                // Initialise the lazy collections while the EntityManager is still open
                mission.getCrew().size();
                mission.getLog().size();
            }
            return Optional.ofNullable(mission);
        });
    }

    public boolean codeNameExists(String codeName) {
        return jpa.read(em -> em
                .createQuery("SELECT COUNT(m) FROM Mission m WHERE LOWER(m.codeName) = :name", Long.class)
                .setParameter("name", codeName.toLowerCase())
                .getSingleResult() > 0);
    }

    public long create(String codeName, String destination, LocalDate launchDate) {
        return jpa.write(em -> {
            Mission mission = new Mission(codeName, destination, launchDate);
            mission.addLogEntry("Mission created.");
            em.persist(mission);          // transient -> managed
            return mission.getId();
        });
    }

    /** Dirty checking: modifying a managed entity is enough, no explicit "update" call. */
    public boolean changeStatus(long id, MissionStatus status) {
        return jpa.write(em -> {
            Mission mission = em.find(Mission.class, id);
            if (mission == null) {
                return false;
            }
            if (mission.getStatus() != status) {
                mission.setStatus(status);
                mission.addLogEntry("Status changed to " + status.getLabel() + ".");
            }
            return true;
        });
    }

    public boolean assign(long missionId, long astronautId) {
        return jpa.write(em -> {
            Mission mission = em.find(Mission.class, missionId);
            Astronaut astronaut = em.find(Astronaut.class, astronautId);
            if (mission == null || astronaut == null) {
                return false;
            }
            mission.assign(astronaut);
            return true;
        });
    }

    public boolean addLogEntry(long missionId, String message) {
        return jpa.write(em -> {
            Mission mission = em.find(Mission.class, missionId);
            if (mission == null) {
                return false;
            }
            mission.addLogEntry(message);   // saved by cascade
            return true;
        });
    }

    /** cascade = ALL removes the log; the join table rows are removed by the owning side. */
    public boolean delete(long id) {
        return jpa.write(em -> {
            Mission mission = em.find(Mission.class, id);
            if (mission == null) {
                return false;
            }
            em.remove(mission);
            return true;
        });
    }
}
