package com.example.expensetracker;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
@RestController                    // returns data as JSON
@RequestMapping("/api/expenses")   // base URL
public class ExpenseController {

    private final ExpenseRepository repository;

    // Spring supplies the repository (dependency injection)
    public ExpenseController(ExpenseRepository repository) {
        this.repository = repository;
    }

    @PostMapping                          // POST means create
    @ResponseStatus(HttpStatus.CREATED)   // status 201
    public Expense create(@Valid @RequestBody Expense expense) {   // JSON -> Java object
        return repository.save(expense);                    // runs INSERT
    }
    @GetMapping   // GET means read
    public java.util.List<Expense> getAll() {
        return repository.findAll();   // runs SELECT
    }
    @PutMapping("/{id}")   // PUT means update
    public Expense update(@PathVariable Long id, @Valid @RequestBody Expense expense) {
        if (!repository.existsById(id)) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        expense.setId(id);                 // keep the same id
        return repository.save(expense);   // existing id, so it runs UPDATE
    }
    @DeleteMapping("/{id}")                  // DELETE means remove
    @ResponseStatus(HttpStatus.NO_CONTENT)   // status 204: done, nothing to return
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);           // runs DELETE
    }
}