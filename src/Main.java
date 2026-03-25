import java.util.Scanner;
public class Main {
    public static void main(String[] args){

        FinanceManager fm;
        if (args.length > 0) {
            fm = FileHandler.loadFromCSV(args[0]);
        } else {
            fm = new FinanceManager();
        }

        Scanner scan = new Scanner(System.in);
        
        while (true) {
            System.out.println("----- PERSONAL FINANCE TRACKER -----");
            System.out.println();
            System.out.println("  -- DATA ENTRY --");
            System.out.println("  1.  Add a new Expense Category");
            System.out.println("  2.  Add a Transaction");
            System.out.println("  3.  Set/Update Monthly Budget");
            System.out.println("  4.  Set a Savings Goal");
            System.out.println();
            System.out.println("  -- GENERAL REPORTS --");
            System.out.println("  5.  View All Transactions");
            System.out.println("  6.  View Budget Status");
            System.out.println();
            System.out.println("  -- ANALYTICAL INSIGHTS --");
            System.out.println("  7.  Category Breakdown (% of spending)");
            System.out.println("  8.  Budget Alerts (over budget)");
            System.out.println("  9.  Monthly Average (daily spending)");
            System.out.println("  10. Top 5 Expenses");
            System.out.println();
            System.out.println("  -- FORECASTING --");
            System.out.println("  11. Savings Progress");
            System.out.println("  12. Category Search");
            System.out.println("  13. High Spend Days");
            System.out.println("  14. Monthly Forecast");
            System.out.println("  15. Clean Slate (reset monthly data)");
            System.out.println();
            System.out.println("  16. Exit");
            System.out.println("======================================");
            System.out.print("  Enter your choice: ");

            int choice = scan.nextInt();
            scan.nextLine();

            System.out.println();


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
