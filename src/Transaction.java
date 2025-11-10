import java.util.Date;

class Transaction {
    private final String category;
    private final double amount;
    private final Date date;

    public Transaction(String category, double amount) {
        this.category = category;
        this.amount = amount;
        this.date = new Date();
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }
}
