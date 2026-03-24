/**
 * A spending category that keeps track of how much has been spent
 * and whether a budget limit has been set. Categories can be sorted
 * alphabetically using compareTo.
 *
 * @author Abdulrehman
 * @version 1.0
 * @since 2026-03-23
 */
public class Category extends FinancialItem implements Comparable<Category> {
    private double totalSpent;
    private double budgetLimit;

    /**
     * Creates a new Category with the given name.
     * Spending and budget both start at zero.
     *
     * @param name the name of the category
     */
    public Category(String name) {
        super(name);
        this.totalSpent = 0.0;
        this.budgetLimit = 0.0;
    }

    /**
     * Returns how much has been spent in this category so far.
     *
     * @return total spent as a double
     */
    public double getTotalSpent() {
        return this.totalSpent;
    }

    /**
     * Returns the budget limit for this category.
     *
     * @return budget limit as a double
     */
    public double getBudgetLimit() {
        return this.budgetLimit;
    }

    /**
     * Adds the given amount onto the running total spent.
     *
     * @param amount the amount to add
     */
    public void addSpending(double amount) {
        this.totalSpent = this.totalSpent + amount;
    }

    /**
     * Resets the total spent back to zero, used when starting a new month.
     */
    public void resetSpending() {
        this.totalSpent = 0.0;
    }

    /**
     * Sets the monthly budget limit for this category.
     *
     * @param limit the budget limit to set
     */
    public void setBudgetLimit(double limit) {
        this.budgetLimit = limit;
    }

    /**
     * Checks whether a budget has been set for this category.
     *
     * @return true if budget limit is greater than zero, false otherwise
     */
    public boolean hasBudget() {
        if (this.budgetLimit > 0.0) {
            return true;
        }
        return false;
    }

    /**
     * Checks whether spending has gone over the budget limit.
     *
     * @return true if over budget and a budget is set, false otherwise
     */
    public boolean isOverBudget() {
        if (this.budgetLimit < this.totalSpent && hasBudget()) {
            return true;
        }
        return false;
    }

    /**
     * Returns a formatted string with the category name, total spent, and budget limit.
     *
     * @return formatted details string
     */
    public String getDetails() {
        return "Name:" + name + " | Total spent:" + totalSpent + " | Budget limit:" + budgetLimit;
    }

    /**
     * Compares this category to another alphabetically by name.
     *
     * @param other the other Category to compare to
     * @return negative if this comes first, positive if other comes first
     */
    @Override
    public int compareTo(Category other) {
        return this.getName().compareTo(other.getName());
    }
}