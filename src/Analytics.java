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
    }



    /**
     * Prints each category as a percentage of total spending
     */
    public static void printCategoryBreakdown() {
        // Check if categories is empty as its the first thing we neeed to check
        if (Data.categories.isEmpty()) {
            System.out.println("No categories have been added yet.");
            return;
        }

        // Calculate grand total spent across all categories | set a double var
        double grandTotal = 0.0;

        for (String category : Data.categories.keySet()) {
            grandTotal = grandTotal + Data.categories.get(category);
        }

        // Check if nothing has been spent yet do with a simple if loop
        if (grandTotal == 0.0) {
            System.out.println("No transactions have been logged yet.");
            return;
        }

        System.out.println("\n-- CATEGORY BREAKDOWN --");
        // Calculate and print percentage for each category | just loop through all the categorys
        for (String category : Data.categories.keySet()) {

            double spent = Data.categories.get(category);
            double percentage = (spent / grandTotal) * 100;

            // Round to one decimal place
            percentage = Math.round(percentage * 10.0) / 10.0;
            System.out.println(category + ": " + percentage + "%");

        }
    }



    /**
     * Prints all categories that have exceeded their monthly budget
     */
    public static void printBudgetAlerts() {
        // Check if budgets is empty
        if (Data.budgets.isEmpty()) {
            System.out.println("No budgets have been set yet.");
            return;
        }

        System.out.println("\n-- BUDGET ALERTS --");
        boolean anyAlerts = false;

        // Loop through all budgets and check if spending exceeds limit
        for (String category : Data.budgets.keySet()) {

            //Set needs double vars
            double limit = Data.budgets.get(category);
            double spent = Data.categories.get(category);

            if (spent > limit) {
                double overBy = spent - limit;
                System.out.println("ALERT: " + category + " is over budget");
                System.out.println("Limit: $" + limit + " | Spent: $" + spent + " | Over by: $" + overBy);
                anyAlerts = true;
            }

        }

        if (!anyAlerts) {
            System.out.println("All categories are within the budget.");
        }

    }



    /**
     * Calculates and prints average daily spending for the current month
     */
    public static void printMonthlyAverage() {
        // Check if transactions is empty
        if (Data.transactionAmounts.isEmpty()) {
            System.out.println("No transactions have been logged yet.");
            return;
        }

        // Add up all transaction amounts | Set a double var
        double totalSpent = 0.0;

        for (int id : Data.transactionAmounts.keySet()) {
            totalSpent = totalSpent + Data.transactionAmounts.get(id);
        }

        // To calculate the daily average we need to know how many unique days have a transaction using a temporary HashMap
        HashMap<String, Integer> uniqueDays = new HashMap<>();
        for (int id : Data.transactionDates.keySet()) {
            String date = Data.transactionDates.get(id);
            uniqueDays.put(date, 1);
        }

        int numberOfUniqueDays = uniqueDays.size();
        double average = totalSpent / numberOfUniqueDays;

        // Round to two decimal places
        average = Math.round(average * 100.0) / 100.0;

        System.out.println("\n-- MONTHLY AVERAGE --");
        System.out.println("Average Daily Spending: $" + average);
        System.out.println("Based on " + numberOfUniqueDays + " days of transactions.");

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
