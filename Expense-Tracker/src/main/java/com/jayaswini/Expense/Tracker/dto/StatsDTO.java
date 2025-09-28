package com.jayaswini.Expense.Tracker.dto;

import com.jayaswini.Expense.Tracker.entity.Expense;
import com.jayaswini.Expense.Tracker.entity.Income;
import lombok.Data;

@Data
public class StatsDTO {

    private Double income;

    private Double expense;

    private Income latestIncome;

    private Expense latestExpense;

    private Double balance;

    private Double minIncome;

    private Double maxIncome;

    private Double minExpense;

    private Double maxExpense;


}
