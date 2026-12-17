package service;

import exception.ExpenseNotFoundException;
import model.Expense;
import repository.ExpenseRepository;
import repository.InMemoryExpenseRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public class ExpenseService {
    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public Expense addExpense(String title, String category, BigDecimal amount, LocalDate date) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount should be more than zero");
        }
        Expense expense = new Expense(0, title, category, amount, date);
        return repository.save(expense);
    }

    public Expense getExpenseById(long id){
        Optional<Expense> box =repository.findById(id);
        if(box.isEmpty()){
            throw new ExpenseNotFoundException(" Id not found"+ id);
        }
        return box.get();
    }
    public void  deleteExpense(long id){
        Optional<Expense> box =repository.findById(id);
        if(box.isEmpty()){
            throw  new ExpenseNotFoundException("cannot delete , Id not found");
        }
        repository.deleteById(id);
    }

    public List<Expense> getAllExpense(){
        return repository.findAll();
    }
}
