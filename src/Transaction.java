/**
 * Represents a single transaction the user has made. Stores all
 * the details like amount, category, date, and description. Replaces
 * the four parallel HashMaps from the old Data.java. Transactions
 * sort by amount descending so the biggest expenses show up first.
 *
 * @author Abdulrehman
 * @version 1.0
 * @since 2026-03-23
 */
public class Transaction implements Reportable, Comparable<Transaction> {
    private int id;
    private double amount;
    private String category;
    private String date;
    private String description;
    private TransactionType type;

    /**
     * Creates a Transaction with all the required details.
     *
     * @param id          the unique transaction ID
     * @param amount      the transaction amount
     * @param category    the category this transaction belongs to
     * @param date        the date in YYYY-MM-DD format
     * @param description a short description of what the transaction was for
     * @param type        either INCOME or EXPENSE
     */
    public Transaction(int id, double amount, String category, String date, String description, TransactionType type) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
        this.type = type;
    }

    /**
     * Returns the transaction ID.
     *
     * @return transaction ID as an int
     */
    public int getId() {
        return this.id;
    }

    /**
     * Returns the transaction amount.
     *
     * @return amount as a double
     */
    public double getAmount() {
        return this.amount;
    }

    /**
     * Returns the category this transaction belongs to.
     *
     * @return category name as a String
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * Returns the date of the transaction.
     *
     * @return date as a String
     */
    public String getDate() {
        return this.date;
    }

    /**
     * Returns the description of the transaction.
     *
     * @return description as a String
     */
    public String getDescription() {
        return this.description;
    }


    /**
     * Returns whether this transaction is an income or expense.
     *
     * @return TransactionType enum value
     */
    public TransactionType getType() {
        return this.type;
    }

    /**
     * Builds and returns a formatted one-line summary of this transaction.
     * Format: ID: [id] | [date] | [category] | $[amount] | [description]
     *
     * @return formatted summary string
     */
    @Override
    public String getSummary() {
        String sign = (type == TransactionType.INCOME) ? "+" : "-";
        return "ID: " + id + " | " + date + " | " + category + " | " + sign + "$" + String.format("%.2f", amount) + " | " + description;
    }

    /**
     * Returns a string representation by calling getSummary().
     *
     * @return the result of getSummary()
     */
    @Override
    public String toString() {
        return getSummary();
    }

    /**
     * Two transactions are equal if they have the same ID.
     *
     * @param obj the object to compare to
     * @return true if same ID, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Transaction)) return false;
        return this.id == ((Transaction) obj).id;
    }

    /**
     * Returns a hash code based on the transaction ID.
     * Required whenever equals is overridden.
     *
     * @return hash code as an int
     */
    @Override
    public int hashCode() { return Integer.hashCode(id); }

    /**
     * Sorts transactions by amount in descending order so the biggest comes first.
     *
     * @param other the other Transaction to compare to
     * @return negative if this amount is higher, positive if lower
     */
    @Override
    public int compareTo(Transaction other) {
        return Double.compare(other.amount, this.amount);
    }
}