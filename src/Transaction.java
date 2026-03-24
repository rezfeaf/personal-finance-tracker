/**
 * Represents a single transaction the user has made. Stores all
 * the details like amount, category, date, and description. Replaces
 * the four parallel HashMaps from the old Data.java. Transactions
 * sort by amount descending so the biggest expenses show up first.
 *
 * @author Abdulrehman
 */
public class Transaction implements Reportable, Comparable<Transaction> {
    private int id;
    private double amount;
    private String category;
    private String date;
    private String description;
    private TransactionType type;

    public Transaction(int id, double amount, String category, String date, String description, TransactionType type) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
        this.type = type;
    }

    public int getId() {
        return this.id;
    }

    public double getAmount() {
        return this.amount;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDate() {
        return this.date;
    }

    public String getDescription() {
        return this.description;
    }

    public TransactionType getType() {
        return this.type;
    }

    @Override
    public String getSummary() {
        return "ID: " + id + " | " + date + " | " + category + " | $" + String.format("%.2f", amount) + " | " + description;
    }
    @Override
    public String toString() {
        return getSummary();
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Transaction)) return false;
        return this.id == ((Transaction) obj).id;
    }
    @Override
    public int hashCode() { return Integer.hashCode(id); }

    @Override
    public int compareTo(Transaction other) {
        return Double.compare(other.amount, this.amount);
    }
}