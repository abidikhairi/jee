package com.example.mission.web;

import com.example.mission.model.Astronaut;
import com.example.mission.model.Mission;
import com.example.mission.model.MissionStatus;
import com.example.mission.repo.AstronautRepository;
import com.example.mission.repo.Jpa;
import com.example.mission.repo.MissionRepository;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collections;

/** Builds the EntityManagerFactory at startup, seeds demo data, and closes everything at shutdown. */
@WebListener
public class AppListener implements ServletContextListener {

    static final String MISSIONS = "missionRepository";
    static final String ASTRONAUTS = "astronautRepository";

    private EntityManagerFactory factory;

    @Override
    public void contextInitialized(ServletContextEvent event) {
        factory = Persistence.createEntityManagerFactory("missionPU");
        seed();

        Jpa jpa = new Jpa(factory);
        ServletContext context = event.getServletContext();
        context.setAttribute(MISSIONS, new MissionRepository(jpa));
        context.setAttribute(ASTRONAUTS, new AstronautRepository(jpa));
        context.setAttribute("statuses", MissionStatus.values());
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        if (factory != null) {
            factory.close();
        }
        // Unregister the JDBC drivers loaded by this web app, to avoid a memory leak on redeploy
        ClassLoader loader = getClass().getClassLoader();
        Collections.list(DriverManager.getDrivers()).stream()
                .filter(driver -> driver.getClass().getClassLoader() == loader)
                .forEach(driver -> {
                    try {
                        DriverManager.deregisterDriver(driver);
                    } catch (SQLException e) {
                        event.getServletContext().log("Could not deregister " + driver, e);
                    }
                });
    }

    private void seed() {
        factory.runInTransaction(em -> {
            Astronaut amira = new Astronaut("Amira Ben Salah", "Commander");
            Astronaut youssef = new Astronaut("Youssef Trabelsi", "Pilot");
            Astronaut lina = new Astronaut("Lina Haddad", "Geologist");
            Astronaut marco = new Astronaut("Marco Rossi", "Flight engineer");
            Astronaut sana = new Astronaut("Sana Gharbi", "Medical officer");
            for (Astronaut a : new Astronaut[]{amira, youssef, lina, marco, sana}) {
                em.persist(a);
            }

            LocalDate today = LocalDate.now();

            Mission carthage = new Mission("Carthage-1", "Moon", today.minusDays(40));
            carthage.setStatus(MissionStatus.COMPLETED);
            carthage.assign(amira);
            carthage.assign(lina);
            carthage.addLogEntry("Splashdown confirmed. 42 kg of samples on board.");

            Mission jasmine = new Mission("Jasmine", "Low Earth orbit", today.minusDays(6));
            jasmine.setStatus(MissionStatus.IN_FLIGHT);
            jasmine.assign(youssef);
            jasmine.assign(marco);
            jasmine.assign(sana);
            jasmine.addLogEntry("Docking complete. All systems nominal.");

            Mission hannibal = new Mission("Hannibal", "Mars", today.plusDays(210));
            hannibal.assign(amira);
            hannibal.assign(marco);
            hannibal.addLogEntry("Crew selection started.");

            Mission icarus = new Mission("Icarus", "Solar corona probe", today.minusDays(120));
            icarus.setStatus(MissionStatus.ABORTED);
            icarus.addLogEntry("Heat shield anomaly. Mission aborted.");

            for (Mission m : new Mission[]{carthage, jasmine, hannibal, icarus}) {
                em.persist(m);
            }
        });
    }
}
