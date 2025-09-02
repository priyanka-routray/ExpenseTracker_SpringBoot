package com.example.ExpenseTrackerV1.service;



import com.example.ExpenseTrackerV1.dto.ExpenseDto;
import com.example.ExpenseTrackerV1.dto.ExpenseResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface IExpenseService {
    ExpenseResponseDto addExpense(ExpenseDto dto);
    ExpenseResponseDto updateExpense(Long id, ExpenseDto dto);
    void deleteExpense(Long id);
    List<ExpenseResponseDto> getAllExpenses();
    List<ExpenseResponseDto> filterByCategory(Long categoryId);
    List<ExpenseResponseDto> filterByDateRange(LocalDate startDate, LocalDate endDate);
}
