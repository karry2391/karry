package com.myfitness.dao;

import com.myfitness.model.CheckinRecord;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class CheckinDao {
    private final Map<String, List<CheckinRecord>> records = new ConcurrentHashMap<>();

    public List<CheckinRecord> list(String username) {
        return records.computeIfAbsent(username, key -> new ArrayList<>());
    }

    public void save(String username, CheckinRecord record) {
        List<CheckinRecord> userRecords = list(username);
        userRecords.removeIf(r -> r.getDate().equals(record.getDate()));
        userRecords.add(record);
        userRecords.sort(Comparator.comparing(CheckinRecord::getDate).reversed());
    }

    public List<CheckinRecord> findBetween(String username, LocalDate from, LocalDate to) {
        List<CheckinRecord> userRecords = list(username);
        List<CheckinRecord> result = new ArrayList<>();
        for (CheckinRecord record : userRecords) {
            if ((record.getDate().isEqual(from) || record.getDate().isAfter(from)) &&
                    (record.getDate().isEqual(to) || record.getDate().isBefore(to))) {
                result.add(record);
            }
        }
        return result;
    }
}
