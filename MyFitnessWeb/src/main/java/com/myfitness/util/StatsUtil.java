package com.myfitness.util;

import com.myfitness.model.CheckinRecord;
import com.myfitness.model.StatsSummary;

import java.util.List;

public class StatsUtil {
    public static StatsSummary summarize(List<CheckinRecord> records) {
        int totalMinutes = 0;
        int totalActions = 0;
        for (CheckinRecord record : records) {
            totalMinutes += record.getTotalMinutes();
            totalActions += record.getPerformedActions().size();
        }
        return new StatsSummary(records.size(), totalMinutes, totalActions);
    }
}
