package com.myfitness.model;

public class Action {
    private int id;
    private String name;
    private String targetMuscle;
    private String description;

    public Action(int id, String name, String targetMuscle, String description) {
        this.id = id;
        this.name = name;
        this.targetMuscle = targetMuscle;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTargetMuscle() {
        return targetMuscle;
    }

    public String getDescription() {
        return description;
    }
}
