import java.util.Scanner;

/**
 * Main
 *
 * @author Lucas Chow
 * @date March 2026
 * @tutorial T10
 */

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
            System.out.println("  -- FILE OPTIONS --");
            System.out.println("  16. Save Data to File");
            System.out.println("  17. Load Data from File");
            System.out.println();
            System.out.println("  18. Exit");
            System.out.println("======================================");
            System.out.print("  Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                continue;
            }

            System.out.println();

            switch (choice) {
                case 1:
                    System.out.println("Enter the category you want to add:");
                    fm.addCategory(scan.nextLine());
                    break;

                case 2:
                    try {
                        System.out.println("Enter the amount of the transaction:");
                        double amount = Double.parseDouble(scan.nextLine());
                        System.out.println("Enter the category of the transaction:");
                        String category = scan.nextLine();
                        System.out.println("Enter the date of the transaction (YYYY-MM-DD):");
                        String date = scan.nextLine();
                        System.out.println("Enter the description of the transaction:");
                        String description = scan.nextLine();
                        System.out.println("Is this an INCOME or EXPENSE?");
                        TransactionType type = TransactionType.valueOf(scan.nextLine().toUpperCase());
                        fm.addTransaction(amount, category, date, description, type);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: Type must be INCOME or EXPENSE.");
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Enter the category to set budget for:");
                        String cat = scan.nextLine();
                        System.out.println("Enter the budget limit:");
                        double limit = Double.parseDouble(scan.nextLine());
                        fm.setMonthlyBudget(cat, limit);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number.");
                    }
                    break;

                case 4:
                    try {
                        System.out.println("Enter the name of your savings goal:");
                        String goalName = scan.nextLine();
                        System.out.println("Enter the target amount:");
                        double target = Double.parseDouble(scan.nextLine());
                        fm.addSavingsGoal(goalName, target);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number.");
                    }
                    break;

                case 5:
                    fm.printAllTransactions();
                    break;

                case 6:
                    Analytics.printBudgetStatus(fm);
                    break;

                case 7:
                    Analytics.printCategoryBreakdown(fm);
                    break;

                case 8:
                    Analytics.printBudgetAlerts(fm);
                    break;

                case 9:
                    Analytics.printMonthlyAverage(fm);
                    break;

                case 10:
                    Analytics.printTopExpenses(fm);
                    break;

                case 11:
                    Advanced.saving_progress(fm);
                    break;

                case 12:
                    System.out.println("Enter the category you want to search:");
                    Advanced.categorySearch(scan.nextLine(), fm);
                    break;

                case 13:
                    Advanced.printHighSpendDays(fm);
                    break;

                case 14:
                    Advanced.printMonthlyForecast(fm);
                    break;

                case 15:
                    fm.cleanSlate();
                    break;

                case 16:
                    System.out.println("Enter filename prefix to save (e.g. mydata):");
                    FileHandler.saveToCSV(fm, scan.nextLine());
                    break;

                case 17:
                    System.out.println("Enter filename prefix to load (e.g. mydata):");
                    fm = FileHandler.loadFromCSV(scan.nextLine());
                    break;

                case 18:
                    System.out.println("System closing....");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 1-18.");
                    break;
            }
        }
    }
}