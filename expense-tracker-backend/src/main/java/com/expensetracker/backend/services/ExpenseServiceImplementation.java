package com.expensetracker.backend.services;

import org.springframework.stereotype.Service;

import com.expensetracker.backend.dto.CreateExpenseRequest;
import com.expensetracker.backend.models.Expense;
import com.expensetracker.backend.models.ExpenseCategory;
import com.expensetracker.backend.repositories.ExpenseRepository;


import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImplementation implements ExpenseService {
    private final ExpenseRepository expenseRepository;

    @Override
    public Expense createExpense(CreateExpenseRequest request) {
        Expense expense = Expense.builder()
            .description(request.getDescription())
            .amount(request.getAmount())
            .category(request.getCategory())
            .build();
        
        return expenseRepository.save(expense);
    }

    @Override
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    @Override
    public List<Expense> getExpensesByCategory(ExpenseCategory category) {
        return expenseRepository.findByCategory(category);
    }

    @Override
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    @Override
    public Double getTotalExpenses() {
        return expenseRepository.findAll()
            .stream()
            .mapToDouble(Expense::getAmount)
            .sum();
    }

    @Override
    public Double getTotalExpensesByCategory(ExpenseCategory category) {
        return expenseRepository.findByCategory(category)
            .stream()
            .mapToDouble(Expense::getAmount)
            .sum();
    }

}
