package com.expensetracker.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.expensetracker.backend.models.ExpenseCategory;
import com.expensetracker.backend.models.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByCategory(ExpenseCategory category);

}
