/**
 * A spending category that keeps track of how much has been spent
 * and whether a budget limit has been set. Categories can be sorted
 * alphabetically using compareTo.
 *
 * @author Abdulrehman
 */
public class Category extends FinancialItem implements Comparable<Category> {
    private double totalSpent;
    private double budgetLimit;
    public Category(String name){
        super(name);
        this.totalSpent=0.0;
        this.budgetLimit=0.0;
    }
    public double getTotalSpent(){
        return this.totalSpent;
    }
    public double getBudgetLimit(){
        return this.budgetLimit;
    }
    public void addSpending(double amount){
        this.totalSpent=this.totalSpent+amount;
    }
    public void resetSpending(){
        this.totalSpent=0.0;
    }
    public void setBudgetLimit(double limit){
        this.budgetLimit=limit;
    }
    public boolean hasBudget(){
        if (this.budgetLimit>0.0){
            return true;
        }
        return false;
    }
    public boolean isOverBudget(){
        if (this.budgetLimit<this.totalSpent && hasBudget()){
            return true;
        }
        return false;
    }
    public String getDetails(){
        return "Name:"+name+""+"Total spent:"+totalSpent+""+"Budget limit:"+ budgetLimit;
    }
    @Override
    public int compareTo(Category other){
        return this.getName().compareTo(other.getName());
    }

}
