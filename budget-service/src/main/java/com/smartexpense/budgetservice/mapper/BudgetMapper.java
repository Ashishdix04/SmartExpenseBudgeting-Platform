package com.smartexpense.budgetservice.mapper;

import com.smartexpense.budgetservice.dto.BudgetDto;
import com.smartexpense.budgetservice.entity.Budget;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BudgetMapper {
    BudgetMapper INSTANCE = Mappers.getMapper(BudgetMapper.class);
    BudgetDto toDto(Budget budget);
    Budget toEntity(BudgetDto budgetDto);
}
