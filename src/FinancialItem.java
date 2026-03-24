/**
 * The parent class for Category and SavingsGoal. Holds the name field
 * and basic get/set methods that all financial items share. Subclasses
 * must implement getDetails() to describe themselves.
 *
 * @author Abdulrehman
 */
public abstract class FinancialItem {
    protected String name;
    public FinancialItem(String Name){
        this.name=Name;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String newname){
        this.name=newname;
    }
    abstract String getDetails();
    public String toString(){
        return getDetails();
    }
}
