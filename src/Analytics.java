import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Analytics {

    /**
     * Prints the current budget status for all categories
     * Shows limit amount spent and remaining balance
     */
    public static void printBudgetStatus() {
        // Check if budgets is empty
        if (Data.budgets.isEmpty()) {
            System.out.println("No budgets have been set yet.");
            return;
        }

        System.out.println("\n--BUDGET STATUS--");
        // Loop through all categories that have a budget
        for (String category : Data.budgets.keySet()) {
            double limit = Data.budgets.get(category);
            double spent = Data.categories.get(category);
            double remaining = limit - spent;
            System.out.println(category + " | Limit: $" + limit + " | Spent: $" + spent + " | Remaining: $" + remaining);
        }
        System.out.println("-----------------\n");
    }



    /**
     * Prints each category as a percentage of total spending
     */
    public static void printCategoryBreakdown() {
        // TODO: check if categories is empty print message if so
        // TODO: loop through Data.categories.values() to calculate grand total
        // TODO: print ex: "Food: 45.2%"
    }



    /**
     * Prints all categories that have exceeded their monthly budget
     */
    public static void printBudgetAlerts() {
        // TODO: check if budgets is empty print message if so
        // TODO: loop through Data.budgets.keySet()
        // TODO: if spent > limit print warning
        // ex: "ALERT: Food over budget! Limit: $500.00 Spent: $520.00 Over by: $20.00"
    }



    /**
     * Calculates and prints average daily spending for the current month
     */
    public static void printMonthlyAverage() {
        // TODO: check if transactionAmounts is empty print message if so
        // TODO: loop through Data.transactionAmounts.values() and add up all amounts
        // TODO: loop through Data.transactionDates.values() and count unique days use a temporary HashMap<String, Integer> to track unique dates
        // TODO: double average = totalSpent / numberOfUniqueDays
        // TODO: print ex: "Average Daily Spending: $34.50"
    }



    /**
     * Prints the top 5 largest transactions
     */
    public static void printTopExpenses() {
        // TODO: check if transactionAmounts is empty, print message if so
        // TODO: get all keys into an ArrayList<Integer>
        // TODO: sort keys by their amount value descending Collections.sort and compare Data.transactionAmounts.get(id)
        // TODO: loop through top 5 keys and print each transaction
        // ex: "1. $250.00 Rent 2025-03-01 Monthly rent payment"
    }

}
