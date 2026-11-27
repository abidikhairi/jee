package com.example.mission.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "mission")
@NamedQuery(name = "Mission.countByStatus",
        query = "SELECT m.status, COUNT(m) FROM Mission m GROUP BY m.status")
public class Mission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code_name", nullable = false, unique = true, length = 40)
    private String codeName;

    @Column(nullable = false, length = 60)
    private String destination;

    @Column(name = "launch_date", nullable = false)
    private LocalDate launchDate;

    /** STRING, never ORDINAL: reordering the enum would silently corrupt the data. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MissionStatus status = MissionStatus.PLANNED;

    /** Optimistic locking: two concurrent updates cannot silently overwrite each other. */
    @Version
    private long version;

    /** Owning side: it declares the join table. */
    @ManyToMany
    @JoinTable(name = "mission_crew",
            joinColumns = @JoinColumn(name = "mission_id"),
            inverseJoinColumns = @JoinColumn(name = "astronaut_id"))
    @OrderBy("name")
    private Set<Astronaut> crew = new LinkedHashSet<>();

    /** Log entries live and die with their mission. */
    @OneToMany(mappedBy = "mission", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("createdAt DESC, id DESC")
    private List<LogEntry> log = new ArrayList<>();

    /** Required by JPA. */
    protected Mission() {
    }

    public Mission(String codeName, String destination, LocalDate launchDate) {
        this.codeName = codeName;
        this.destination = destination;
        this.launchDate = launchDate;
    }

    /** Keeps both sides of the relationship consistent. */
    public void addLogEntry(String message) {
        log.add(new LogEntry(this, message));
    }

    public void assign(Astronaut astronaut) {
        crew.add(astronaut);
    }

    public Long getId() {
        return id;
    }

    public String getCodeName() {
        return codeName;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getLaunchDate() {
        return launchDate;
    }

    public MissionStatus getStatus() {
        return status;
    }

    public void setStatus(MissionStatus status) {
        this.status = status;
    }

    public Set<Astronaut> getCrew() {
        return crew;
    }

    public List<LogEntry> getLog() {
        return log;
    }
}
