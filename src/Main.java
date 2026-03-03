import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scan =new Scanner(System.in);
        while (true) {
            System.out.println("====== Personal Finance Tracker ======\n" +
                    "\n" +
                    "1.Add a new Expense Category\n" +
                    "\n" +
                    "2.Add a Transaction (Amount, Category, Date, Description)\n" +
                    "\n" +
                    "3.Set/Update Monthly Budget\n" +
                    "\n" +
                    "4.Set a Savings Goal\n" +
                    "\n" +
                    "5.Print all transactions in chronological order\n" +
                    "\n" +
                    "6.Print current budget status for all categories\n" +
                    "\n" +
                    "7.Category Breakdown (total spending per category as %)\n" +
                    "\n" +
                    "8.Budget Alerts (spending over budget)\n" +
                    "\n" +
                    "9.Monthly Average (average daily spending)\n" +
                    "\n" +
                    "10.Top Expenses (top 5 transactions)\n" +
                    "\n" +
                    "11.Savings Progress (percentage & remaining)\n" +
                    "\n" +
                    "12.Category Search (list all transactions in a category)\n" +
                    "\n" +
                    "13.High-Spend Days (day of week with most spending)\n" +
                    "\n" +
                    "14.Forecast (predict end-of-month spending)\n" +
                    "\n" +
                    "15.Clean Slate (export & reset monthly data)\n" +
                    "\n" +
                    "16.Exit\n" +
                    "\n" +
                    "Enter your choice:");
            int choice = scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Enter the category you want to add");
                    String category=scan.nextLine();
                    Data.addCategory(category);
                    break;
                case 2:
                    System.out.println("Enter the Amount of the transaction");
                    double amount=scan.nextDouble();
                    scan.nextLine();
                    System.out.println("Enter the Category of the transaction");
                    String categories= scan.nextLine();
                    System.out.println("Enter the Date of the transaction");
                    String date= scan.nextLine();
                    System.out.println("Enter the Description of the transaction");
                    String description= scan.nextLine();
                    Data.addTransaction(amount,categories,date,description);
                    break;
                case 3:
                    System.out.println("Enter the category you want to set the budget for");
                    String cat=scan.nextLine();
                    System.out.println("Enter the limit of your budget");
                    double limit=scan.nextDouble();
                    scan.nextLine();
                    Data.setMonthlyBudget(cat,limit);
                    break;
                case 4:
                    System.out.println("Enter the name of your saving");
                    String goalName=scan.nextLine();
                    System.out.println("Enter the target amount for this goal");
                    double target= scan.nextDouble();
                    Data.setSavingsGoal(goalName,target);
                    scan.nextLine();
                    break;
                case 5:
                    Data.printAllTransactions();
                    break;
                case 6:
                    Analytics.printBudgetStatus();
                     break;
                case 7:
                    Analytics.printCategoryBreakdown();
                    break;
                case 8:
                    Analytics.printBudgetAlerts();
                    break;
                case 9:
                    Analytics.printMonthlyAverage();
                    break;
                case 10:
                    Analytics.printTopExpenses();
                    break;
                case 11:
                    Advanced.saving_progress();
                    break;
                case 12:
                    System.out.println("Enter the Category you want to search");
                    String category_search=scan.nextLine();
                    Advanced.category_Search(category_search);
                    break;
                case 13:
                    Advanced.printHighSpendDays();
                    break;
                case 14:
                    Advanced.printMonthlyForecast();
                    break;
                case 15:
                    Advanced.cleanSlate();
                    break;
                case 16:
                    System.out.println("System closing....");
                    return;
                default:
                    System.out.println("Invalid choice");
                    break;


            }
        }
    }
}
