package com.smartexpense.budgetservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BudgetDto {
    private Long id;
    private String username;
    private BigDecimal amount;
    private String category;
}
