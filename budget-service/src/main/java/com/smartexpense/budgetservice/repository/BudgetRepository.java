package com.smartexpense.budgetservice.repository;

import com.smartexpense.budgetservice.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {
    List<Budget> findByUsername(String username);
}
