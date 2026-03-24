/**
 * Represents a savings goal the user is working toward. Stores
 * the goal name and the target amount they want to reach.
 *
 * @author Abdulrehman
 */
public class SavingsGoal extends FinancialItem {
    private double targetAmount;
    public SavingsGoal(String name,double targetAmount){
        super(name);
        this.targetAmount=targetAmount;
    }
    public double getTargetAmount(){
        return this.targetAmount;
    }
    public void setTargetAmount(double amount){
        this.targetAmount=amount;
    }
    public String getDetails(){
        return "Name:"+ name +"|"+"Target:"+targetAmount;
    }
}
