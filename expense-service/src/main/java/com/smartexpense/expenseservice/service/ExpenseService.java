package com.smartexpense.expenseservice.service;

import com.smartexpense.expenseservice.dto.ExpenseDto;
import java.util.List;

public interface ExpenseService {
    ExpenseDto getExpenseById(Long id);
    List<ExpenseDto> getExpensesByUsername(String username);
    List<ExpenseDto> getAllExpenses();
    ExpenseDto createExpense(ExpenseDto expenseDto);
    void deleteExpense(Long id);
}
