package com.example.ExpenseTrackerV1.service;



import com.example.ExpenseTrackerV1.dto.ExpenseDto;
import com.example.ExpenseTrackerV1.dto.ExpenseResponseDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class ExpenseService implements IExpenseService{
    @Override
    public ExpenseResponseDto addExpense(ExpenseDto dto) {
        return null;
    }

    @Override
    public ExpenseResponseDto updateExpense(Long id, ExpenseDto dto) {
        return null;
    }

    @Override
    public void deleteExpense(Long id) {

    }

    @Override
    public List<ExpenseResponseDto> getAllExpenses() {
        return List.of();
    }

    @Override
    public List<ExpenseResponseDto> filterByCategory(Long categoryId) {
        return List.of();
    }

    @Override
    public List<ExpenseResponseDto> filterByDateRange(LocalDate startDate, LocalDate endDate) {
        return List.of();
    }
}
