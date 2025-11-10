import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Wallet {
    private List<Transaction> transactions = new ArrayList<>();
    private Map<String, Category> categories = new HashMap<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void addCategory(Category category) {
        categories.put(category.getName(), category);
    }

    public double getTotalIncome() {
        return transactions.stream()
                .filter(t -> t.getAmount() > 0)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getTotalExpenses() {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public Map<String, Double> getExpensesByCategory() {
        Map<String, Double> expensesByCategory = new HashMap<>();
        for (Transaction transaction : transactions) {
            if (transaction.getAmount() < 0) {
                expensesByCategory.merge(transaction.getCategory(), -transaction.getAmount(), Double::sum);
            }
        }
        return expensesByCategory;
    }
}
