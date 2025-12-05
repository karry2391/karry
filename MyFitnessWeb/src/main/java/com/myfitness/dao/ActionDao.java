package com.myfitness.dao;

import com.myfitness.model.Action;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ActionDao {
    private final Map<String, List<Action>> actions = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(100);

    public ActionDao() {
        List<Action> defaults = new ArrayList<>();
        defaults.add(new Action(1, "俯卧撑", "胸部", "徒手胸部动作"));
        defaults.add(new Action(2, "深蹲", "腿部", "自重或杠铃深蹲"));
        defaults.add(new Action(3, "硬拉", "后链", "基础力量动作"));
        actions.put("__default__", defaults);
    }

    public List<Action> list(String username) {
        List<Action> merged = new ArrayList<>(actions.getOrDefault("__default__", Collections.emptyList()));
        merged.addAll(actions.computeIfAbsent(username, key -> new ArrayList<>()));
        return merged;
    }

    public void addCustom(String username, String name, String target, String description) {
        List<Action> userActions = actions.computeIfAbsent(username, key -> new ArrayList<>());
        userActions.add(new Action(idGenerator.getAndIncrement(), name, target, description));
    }
}
