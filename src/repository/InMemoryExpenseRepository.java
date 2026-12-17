package repository;
import model.Expense;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.util.Optional;

public class InMemoryExpenseRepository implements ExpenseRepository{
    private final Map<Long,Expense> storage = new HashMap<>();
    private long nextId= 1;

    @Override
    public Expense save(Expense expense) {
        Expense toSave = expense;
        if(expense.getId()==0){
            toSave = new Expense(nextId++,
                    expense.getTitle(),
                    expense.getCategory(),
                    expense.getAmount(),
                    expense.getDate()
                    );
        }
        storage.put(toSave.getId(), toSave);
        return toSave;
    }
    @Override
    public Optional<Expense> findById(long id){
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Expense> findAll() {
        return new ArrayList<>(storage.values());
    }
    @Override
    public void deleteById(long id){
        storage.remove(id);
    }
}
