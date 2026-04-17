package com.smartexpense.expenseservice.mapper;

import com.smartexpense.expenseservice.dto.ExpenseDto;
import com.smartexpense.expenseservice.entity.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    ExpenseMapper INSTANCE = Mappers.getMapper(ExpenseMapper.class);
    ExpenseDto toDto(Expense expense);
    Expense toEntity(ExpenseDto expenseDto);
}
