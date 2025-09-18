package com.example.ExpenseTrackerV1.service;

import com.example.ExpenseTrackerV1.dto.CategoryDto;
import com.example.ExpenseTrackerV1.dto.CategoryResponseDto;

import java.util.List;

public interface ICategoryService {
    CategoryResponseDto addCategory(CategoryDto dto);
    CategoryResponseDto updateCategory(CategoryDto dto);
    void deleteCategory(Long id);
    List<CategoryResponseDto> getAllCategory();
}
