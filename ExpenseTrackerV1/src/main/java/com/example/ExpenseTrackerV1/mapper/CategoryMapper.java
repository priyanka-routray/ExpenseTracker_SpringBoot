package com.example.ExpenseTrackerV1.mapper;

import com.example.ExpenseTrackerV1.dto.CategoryResponseDto;
import com.example.ExpenseTrackerV1.entity.Category;

public class CategoryMapper {
    public static CategoryResponseDto toDto(Category cat){
        CategoryResponseDto dto = new CategoryResponseDto();
        dto.setId(cat.getId());
        dto.setName(cat.getName());
        return dto;
    }

}
