package com.smartexpense.budgetservice.service.impl;

import com.smartexpense.budgetservice.dto.BudgetDto;
import com.smartexpense.budgetservice.entity.Budget;
import com.smartexpense.budgetservice.exception.CustomException;
import com.smartexpense.budgetservice.mapper.BudgetMapper;
import com.smartexpense.budgetservice.repository.BudgetRepository;
import com.smartexpense.budgetservice.service.BudgetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BudgetServiceImpl implements BudgetService {
    private final BudgetRepository budgetRepository;
    private final BudgetMapper budgetMapper;

    @Override
    public BudgetDto getBudgetById(Long id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new CustomException("Budget not found"));
        return budgetMapper.toDto(budget);
    }

    @Override
    public List<BudgetDto> getBudgetsByUsername(String username) {
        return budgetRepository.findByUsername(username).stream()
                .map(budgetMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BudgetDto> getAllBudgets() {
        return budgetRepository.findAll().stream()
                .map(budgetMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BudgetDto createBudget(BudgetDto budgetDto) {
        Budget budget = budgetMapper.toEntity(budgetDto);
        budget = budgetRepository.save(budget);
        log.info("Budget created: {}", budget.getId());
        return budgetMapper.toDto(budget);
    }

    @Override
    public void deleteBudget(Long id) {
        if (!budgetRepository.existsById(id)) {
            throw new CustomException("Budget not found");
        }
        budgetRepository.deleteById(id);
        log.info("Budget deleted: {}", id);
    }
}
