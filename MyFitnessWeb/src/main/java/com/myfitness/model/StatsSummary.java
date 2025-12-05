package com.myfitness.model;

public class StatsSummary {
    private int totalCheckins;
    private int totalMinutes;
    private int totalActions;

    public StatsSummary(int totalCheckins, int totalMinutes, int totalActions) {
        this.totalCheckins = totalCheckins;
        this.totalMinutes = totalMinutes;
        this.totalActions = totalActions;
    }

    public int getTotalCheckins() {
        return totalCheckins;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public int getTotalActions() {
        return totalActions;
    }
}
