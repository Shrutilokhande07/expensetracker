package com.example.expensetracker;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;
@Entity   // this class is a table
public class Expense {

    @Id   // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // auto increment
    private Long id;
    @NotBlank  
    private String title;
    @NotNull
    @Positive  
    private BigDecimal amount; 
    @NotBlank// accurate for money
    private String category;
    @NotNull
    private LocalDate expenseDate;
    private String notes;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDate getExpenseDate() { return expenseDate; }
    public void setExpenseDate(LocalDate expenseDate) { this.expenseDate = expenseDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}