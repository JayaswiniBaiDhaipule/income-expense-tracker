package com.jayaswini.Expense.Tracker.dto;

import com.jayaswini.Expense.Tracker.entity.Expense;
import com.jayaswini.Expense.Tracker.entity.Income;
import lombok.Data;

import java.util.List;

@Data
public class GraphDTO {

    private List<Expense> expenseList;

    private List<Income> incomeList;
}
