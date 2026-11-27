package com.example.mission.model;

public enum MissionStatus {
    PLANNED("Planned"),
    IN_FLIGHT("In flight"),
    COMPLETED("Completed"),
    ABORTED("Aborted");

    private final String label;

    MissionStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
