package service;

import exception.ExpenseNotFoundException;
import model.Expense;
import repository.ExpenseRepository;
import repository.InMemoryExpenseRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public class ExpenseService {
    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    private void validateExpense(String title, String category, BigDecimal amount, LocalDate date) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount should be more than zero");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be Empty");
        }
    }

    public Expense addExpense(String title, String category, BigDecimal amount, LocalDate date) {
        validateExpense(title, category, amount, date);
        Expense expense = new Expense(0, title.trim(), category, amount, date);
        return repository.save(expense);
    }
    public Expense updateExpense(long id, String title, String category, BigDecimal amount){
        Optional<Expense> box = repository.findById(id);
        if(box.isEmpty()){
            throw new ExpenseNotFoundException("Cannot be Updated, Expense not Found ID: "+id);
        }
        Expense existing = box.get();
        validateExpense(title.trim(), category, amount, existing.getDate());

        Expense updated = new Expense(existing.getId(), title.trim(), category, amount, existing.getDate());
        return repository.save(updated);
    }
    public Expense getExpenseById(long id) {
        Optional<Expense> box = repository.findById(id);
        if (box.isEmpty()) {
            throw new ExpenseNotFoundException("Id not found" + id);
        }
        return box.get();
    }

    public void deleteExpense(long id) {
        Optional<Expense> box = repository.findById(id);
        if (box.isEmpty()) {
            throw new ExpenseNotFoundException("cannot delete, Id not found " + id);
        }
        repository.deleteById(id);
    }

    public List<Expense> getAllExpense() {
        return repository.findAll();
    }

    public BigDecimal getTotalSpending() {
        BigDecimal total = BigDecimal.ZERO;
        for (Expense e : repository.findAll()) {
            total = total.add(e.getAmount());
        }
        return total;
    }

    public List<Expense> getExpenseByCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("cannot be empty");
        }
        List<Expense> result = new ArrayList<>();
        for (Expense e : repository.findAll()) {
            if (e.getCategory().trim().equalsIgnoreCase(category.trim())) {
                result.add(e);
            }
        }
        return result;
    }
}
