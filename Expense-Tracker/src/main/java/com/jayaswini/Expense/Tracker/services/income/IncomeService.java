package com.jayaswini.Expense.Tracker.services.income;

import com.jayaswini.Expense.Tracker.dto.IncomeDTO;
import com.jayaswini.Expense.Tracker.entity.Income;

import java.util.List;

public interface IncomeService {
    Income postIncome(IncomeDTO incomeDTO);

    List<IncomeDTO> getAllIncome();

    Income updateIncome(Long id, IncomeDTO incomeDTO);

    Income getIncomeById(Long id);

    void deleteIncome(Long id);
}
