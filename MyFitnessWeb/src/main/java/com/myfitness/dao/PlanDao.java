package com.myfitness.dao;

import com.myfitness.model.Plan;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class PlanDao {
    private final Map<String, List<Plan>> plans = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public List<Plan> list(String username) {
        return plans.computeIfAbsent(username, key -> new ArrayList<>());
    }

    public Plan find(String username, int id) {
        return list(username).stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public void save(String username, Plan plan) {
        List<Plan> userPlans = list(username);
        if (plan.getId() == 0) {
            Plan newPlan = new Plan(idGenerator.getAndIncrement(), plan.getTitle(), plan.getDescription());
            newPlan.setActions(new ArrayList<>(plan.getActions()));
            userPlans.add(newPlan);
        } else {
            userPlans.removeIf(p -> p.getId() == plan.getId());
            userPlans.add(plan);
        }
    }

    public void delete(String username, int id) {
        list(username).removeIf(p -> p.getId() == id);
    }
}
