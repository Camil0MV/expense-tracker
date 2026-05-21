package com.expensetracker.backend.services;

import com.expensetracker.backend.dto.CreateExpenseRequest;
import com.expensetracker.backend.models.Expense;
import com.expensetracker.backend.models.ExpenseCategory;

import java.util.List;

public interface ExpenseService {
    Expense createExpense(CreateExpenseRequest request);

    List<Expense> getAllExpenses();

    List<Expense> getExpensesByCategory(ExpenseCategory category);

    void deleteExpense(Long id);

    Double getTotalExpenses();

    Double getTotalExpensesByCategory(ExpenseCategory category);
}
