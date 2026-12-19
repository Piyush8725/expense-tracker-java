import exception.ExpenseNotFoundException;
import model.Expense;
import repository.ExpenseRepository;
import repository.InMemoryExpenseRepository;
import service.ExpenseService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ExpenseRepository repo = new InMemoryExpenseRepository();
        ExpenseService service = new ExpenseService(repo);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n====Expense Tracker====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total Spending");
            System.out.println("4. Filter By Category");
            System.out.println("5. Delete Expense By ID");
            System.out.println("6. Update Expense By ID");
            System.out.println("7. Exit");
            System.out.print("Choose Option: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.println("Title: ");
                        String title = scanner.nextLine().trim();
                        System.out.println("Category: ");
                        String category = scanner.nextLine().trim();
                        System.out.println("Amount: ");
                        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

                        Expense saved = service.addExpense(title, category, amount, LocalDate.now());
                        System.out.println("Saved: " + saved);
                    }
                    case "2" -> {
                        List<Expense> all = service.getAllExpense();
                        if (all.isEmpty()) {
                            System.out.println("Expense is Empty");
                        } else {
                            for (Expense e : all) {
                                System.out.println(e);
                            }
                        }
                    }
                    case "3" -> {
                        System.out.println("Total Spending: " + service.getTotalSpending());
                    }
                    case "4" -> {
                        System.out.print("Enter Category: ");
                        String c = scanner.nextLine().trim();
                        System.out.println("Expense by Category: " + service.getExpenseByCategory(c));
                    }
                    case "5" -> {
                        System.out.println("Enter ID: ");
                        long id = Long.parseLong(scanner.nextLine().trim());
                        service.deleteExpense(id);
                        System.out.println("Expense Deleted...ID: "+id);
                    }
                    case "6" ->{
                        System.out.println("Enter ID: ");
                        long id = Long.parseLong(scanner.nextLine().trim());
                        Expense existing = service.getExpenseById(id);
                        System.out.println("Current: "+existing);
                        System.out.println("New Title: ");
                        String title = scanner.nextLine().trim();
                        System.out.println("New Category: ");
                        String category = scanner.nextLine().trim();
                        System.out.println("New Amount: ");
                        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
                        Expense updated =service.updateExpense(id, title, category, amount);
                        System.out.println("Updated: "+updated);
                    }
                    case "7" -> {
                        running = false;
                        System.out.println("Exiting.... Bye.........");
                    }
                    default -> System.out.println("Invalid Input Number, Enter  1 to 7");
                }

            }catch (NumberFormatException e){
                System.out.println("Invalid No. Format");
            }
            catch (IllegalArgumentException|ExpenseNotFoundException e){
                System.out.println("Error: "+ e.getMessage());
            }


        }
        scanner.close();

    }
}
