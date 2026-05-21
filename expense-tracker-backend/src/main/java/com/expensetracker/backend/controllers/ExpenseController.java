package com.expensetracker.backend.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.expensetracker.backend.dto.CreateExpenseRequest;
import com.expensetracker.backend.services.ExpenseService;
import com.expensetracker.backend.models.Expense;
import com.expensetracker.backend.models.ExpenseCategory;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Expense createExpense(@RequestBody CreateExpenseRequest request) {
        return expenseService.createExpense(request);
    }
    
    @GetMapping
    public List<Expense> getExpenses(@RequestParam(required = false) ExpenseCategory category) {
        if (category != null) {
            return expenseService.getExpensesByCategory(category);
        }

        return expenseService.getAllExpenses();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }
    
    @GetMapping("/total")
    public Double getTotalExpenses(@RequestParam(required = false) ExpenseCategory category) {
        if (category != null) {
            return expenseService.getTotalExpensesByCategory(category);
        }

        return expenseService.getTotalExpenses();
    }

}
