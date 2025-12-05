package com.myfitness.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CheckinRecord {
    private LocalDate date;
    private List<PerformedAction> performedActions = new ArrayList<>();
    private int totalMinutes;

    public CheckinRecord(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<PerformedAction> getPerformedActions() {
        return performedActions;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public void setTotalMinutes(int totalMinutes) {
        this.totalMinutes = totalMinutes;
    }

    public static class PerformedAction {
        private String name;
        private int sets;
        private int reps;
        private double weight;

        public PerformedAction(String name, int sets, int reps, double weight) {
            this.name = name;
            this.sets = sets;
            this.reps = reps;
            this.weight = weight;
        }

        public String getName() {
            return name;
        }

        public int getSets() {
            return sets;
        }

        public int getReps() {
            return reps;
        }

        public double getWeight() {
            return weight;
        }
    }
}
