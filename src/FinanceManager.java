import java.util.HashMap;
import java.util.Map;

class FinanceManager {
    private Map<String, User> users = new HashMap<>();
    private User currentUser;

    public void registerUser(String username, String password) {
        users.put(username, new User(username, password));
    }

    public boolean loginUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void addIncome(String category, double amount) {
        if (currentUser != null) {
            currentUser.getWallet().addTransaction(new Transaction(category, amount));
        }
    }

    public void addExpense(String category, double amount) {
        if (currentUser != null) {
            currentUser.getWallet().addTransaction(new Transaction(category, -amount));
        }
    }

}
