package com.smartexpense.budgetservice.service;

import com.smartexpense.budgetservice.dto.BudgetDto;
import java.util.List;

public interface BudgetService {
    BudgetDto getBudgetById(Long id);
    List<BudgetDto> getBudgetsByUsername(String username);
    List<BudgetDto> getAllBudgets();
    BudgetDto createBudget(BudgetDto budgetDto);
    void deleteBudget(Long id);
}
