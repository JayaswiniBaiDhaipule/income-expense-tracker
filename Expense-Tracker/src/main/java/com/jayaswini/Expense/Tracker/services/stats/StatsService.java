package com.jayaswini.Expense.Tracker.services.stats;

import com.jayaswini.Expense.Tracker.dto.GraphDTO;
import com.jayaswini.Expense.Tracker.dto.StatsDTO;

public interface StatsService {
    GraphDTO getChartData();

    StatsDTO getStats();
}
