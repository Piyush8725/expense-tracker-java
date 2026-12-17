import exception.ExpenseNotFoundException;
import model.Expense;
import repository.ExpenseRepository;
import  repository.InMemoryExpenseRepository;
import service.ExpenseService;

import java.math.BigDecimal;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args){
        ExpenseRepository repo = new InMemoryExpenseRepository();
        ExpenseService service = new ExpenseService(repo);

        Expense e1 = service.addExpense("Chai", "Food", new BigDecimal("20.00"), LocalDate.now());
        Expense e2 = service.addExpense("Auto", "Travel", new BigDecimal("50.00"), LocalDate.now());

        System.out.println("saved Expenses: ");
        System.out.println(service.getAllExpense());

        System.out.println("\nFind ID 1");
        System.out.println(service.getExpenseById(e1.getId()));

        service.deleteExpense(e1.getId());
        System.out.println("\nAfter deleting ID 1");
        System.out.println(service.getAllExpense());

        System.out.println("\nTrying missing ID 99:");
        try {
            service.getExpenseById(99);
        } catch (ExpenseNotFoundException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
    }
}
