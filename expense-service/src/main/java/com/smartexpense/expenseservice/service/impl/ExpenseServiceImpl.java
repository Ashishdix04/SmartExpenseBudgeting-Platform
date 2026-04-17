package com.smartexpense.expenseservice.service.impl;

import com.smartexpense.expenseservice.dto.ExpenseDto;
import com.smartexpense.expenseservice.entity.Expense;
import com.smartexpense.expenseservice.exception.CustomException;
import com.smartexpense.expenseservice.mapper.ExpenseMapper;
import com.smartexpense.expenseservice.repository.ExpenseRepository;
import com.smartexpense.expenseservice.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExpenseServiceImpl implements ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;

    @Override
    public ExpenseDto getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new CustomException("Expense not found"));
        return expenseMapper.toDto(expense);
    }

    @Override
    public List<ExpenseDto> getExpensesByUsername(String username) {
        return expenseRepository.findByUsername(username).stream()
                .map(expenseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseDto> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(expenseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExpenseDto createExpense(ExpenseDto expenseDto) {
        Expense expense = expenseMapper.toEntity(expenseDto);
        expense = expenseRepository.save(expense);
        log.info("Expense created: {}", expense.getId());
        return expenseMapper.toDto(expense);
    }

    @Override
    public void deleteExpense(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new CustomException("Expense not found");
        }
        expenseRepository.deleteById(id);
        log.info("Expense deleted: {}", id);
    }
}
