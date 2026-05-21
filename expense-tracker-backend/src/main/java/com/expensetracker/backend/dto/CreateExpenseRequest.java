package com.expensetracker.backend.dto;

import com.expensetracker.backend.models.ExpenseCategory;

import lombok.*;

@Data
public class CreateExpenseRequest {
    private String description;
    private Double amount;
    private ExpenseCategory category;

}
