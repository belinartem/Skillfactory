import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FinanceManager financeManager = new FinanceManager();
        Scanner scanner = new Scanner(System.in);

        // Регистрация пользователя
        System.out.print("Введите имя пользователя для регистрации: ");
        String username = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();
        financeManager.registerUser(username, password);
        System.out.println("Пользователь зарегистрирован.");

        // Вход пользователя
        System.out.print("Введите имя пользователя для входа: ");
        String loginUsername = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String loginPassword = scanner.nextLine();

        if (financeManager.loginUser(loginUsername, loginPassword)) {
            System.out.println("Вход выполнен успешно.");
            User currentUser = financeManager.getCurrentUser();

            // Добавление дохода
            System.out.print("Введите категорию дохода: ");
            String incomeCategory = scanner.nextLine();
            System.out.print("Введите сумму дохода: ");
            double incomeAmount = scanner.nextDouble();
            financeManager.addIncome(incomeCategory, incomeAmount);
            System.out.println("Доход добавлен.");

            // Добавление расхода
            System.out.print("Введите категорию расхода: ");
            scanner.nextLine(); // Очистка буфера
            String expenseCategory = scanner.nextLine();
            System.out.print("Введите сумму расхода: ");
            double expenseAmount = scanner.nextDouble();
            financeManager.addExpense(expenseCategory, expenseAmount);
            System.out.println("Расход добавлен.");

            // Вывод статистики
            double totalIncome = currentUser.getWallet().getTotalIncome();
            double totalExpenses = currentUser.getWallet().getTotalExpenses();
            System.out.println("Общий доход: " + totalIncome);
            System.out.println("Общие расходы: " + totalExpenses);
        } else {
            System.out.println("Ошибка входа. Проверьте имя пользователя и пароль.");
        }

        scanner.close();
    }
}
