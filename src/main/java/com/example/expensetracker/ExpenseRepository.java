package com.example.expensetracker;

import org.springframework.data.jpa.repository.JpaRepository;

// <Entity, type of its id>
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}