/**
 * Represents a savings goal the user is working toward. Stores
 * the goal name and the target amount they want to reach.
 *
 * @author Abdulrehman
 */
public class SavingsGoal extends FinancialItem {
    private double targetAmount;

    /**
     * Creates a SavingsGoal with the given name and target amount.
     *
     * @param name         the name of the savings goal
     * @param targetAmount the amount the user wants to save
     */
    public SavingsGoal(String name, double targetAmount) {
        super(name);
        this.targetAmount = targetAmount;
    }

    /**
     * Returns the target amount for this savings goal.
     *
     * @return target amount as a double
     */
    public double getTargetAmount() {
        return this.targetAmount;
    }

    /**
     * Updates the target amount for this savings goal.
     *
     * @param amount the new target amount
     */
    public void setTargetAmount(double amount) {
        this.targetAmount = amount;
    }

    /**
     * Returns a formatted string showing the goal name and target amount.
     *
     * @return formatted details string
     */
    public String getDetails() {
        return "Name:" + name + " | Target: $" + targetAmount;
    }
}
