/**
 * The parent class for Category and SavingsGoal. Holds the name field
 * and basic get/set methods that all financial items share. Subclasses
 * must implement getDetails() to describe themselves.
 *
 * @author Abdulrehman
 */
public abstract class FinancialItem {
    /** The name of this financial item. Protected so subclasses can access it directly. */
    protected String name;

    /**
     * Creates a FinancialItem with the given name.
     *
     * @param Name the name of the financial item
     */
    public FinancialItem(String Name) {
        this.name = Name;
    }

    /**
     * Returns the name of this financial item.
     *
     * @return the name as a String
     */
    public String getName() {
        return this.name;
    }

    /**
     * Updates the name of this financial item.
     *
     * @param newname the new name to set
     */
    public void setName(String newname) {
        this.name = newname;
    }

    /**
     * Returns a detailed description of this financial item.
     * Every subclass must provide its own version of this.
     *
     * @return formatted details string
     */
    public abstract String getDetails();

    /**
     * Returns a string representation by calling getDetails().
     *
     * @return the result of getDetails()
     */
    public String toString() {
        return getDetails();
    }
}
