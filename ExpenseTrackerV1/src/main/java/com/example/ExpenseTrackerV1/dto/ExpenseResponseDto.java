package com.example.ExpenseTrackerV1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ExpenseResponseDto {

    private Long id;
    private String title;
    private Double amount;
    private LocalDate date;
    private Long categoryId;

}
