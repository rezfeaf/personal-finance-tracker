//Name: Jamal

import java.util.HashMap;
import java.util.ArrayList;

public class Data{
    //Making a fixed array of valid days of the week and months of the year
    public static final String[] DAYS_OF_THE_WEEK = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday","Saturday","Sunday"};
    public static final String[] MONTHS = {"January", "February","March","April","May","June","July","August","September","October","November","December"};

    //Adding shared data structures using hashmaps, Categories, Budget, and savings goal
    public static HashMap<String, Double> categories = new HashMap<>();
    public static HashMap<String, Double> budgets = new HashMap<>();
    public static HashMap<String, Double> savingsGoals = new HashMap<>();

    //Adding current savings variable set as 0
    public static double currentSavings = 0.0;




    //Adding transaction parallel hashmaps, all four of them share the same ID
    //EX: ID 1: $45.00, "Food", "2023-1-10", Grocery Run"
    public static HashMap<Integer, Double> transactionAmounts = new HashMap<>();
    public static HashMap<Integer, String> transactionCategories = new HashMap<>();
    public static HashMap<Integer, String> transactionDates = new HashMap<>();
    public static HashMap<Integer, String> transactionDescriptions = new HashMap<>();

    //Making a new variable called nextTransactionID to track every transaction ID
    public static int nextTransactionID = 1;

    //Functions to operate with to do lists, comment to be removed soon
    /**
     * Adds a new expense category if it does not already exist
     * @param category name of the category to add
     */
    public static void addCategory(String category) {

        if (categories.containsKey(category)) {

            System.out.println("Error: Category '" + category + "' already exists.");
        } else {

            categories.put(category, 0.0);

            System.out.println("Success: Category '" + category + "' has been added.");
        }
    }
    /**
     * Logs a new transaction into all four parallel HashMaps
     * @param amount dollar amount spent
     * @param category category this transaction belongs to
     * @param date date as String e.g. "2025-03-01"
     * @param description short description of transaction
     */
    public static void addTransaction(double amount, String category, String date, String description) {

        if (!categories.containsKey(category)) {
            System.out.println("Error: Category '" + category + "' does not exist. Transaction cancelled.");
            return;
        }


        transactionAmounts.put(nextTransactionID, amount);


        transactionCategories.put(nextTransactionID, category);


        transactionDates.put(nextTransactionID, date);


        transactionDescriptions.put(nextTransactionID, description);


        double currentTotal = categories.get(category);
        categories.put(category, currentTotal + amount);


        int usedID = nextTransactionID; // Capture for the print message
        nextTransactionID++;

        System.out.println("Success: Transaction ID " + usedID + " added to " + category + ".");

    }
    /**
     * Sets or updates the monthly budget limit for a category
     * @param category the category to set a budget for
     * @param limit the maximum spending amount
     */
    public static void setMonthlyBudget(String category, double limit) {

        if (!categories.containsKey(category)) {
            System.out.println("Error: Category '" + category + "' does not exist. Budget not set.");
            return;
        }


        budgets.put(category, limit);


        System.out.println("Success: Monthly budget for '" + category + "' set to $" + limit);

    }
    /**
     * Sets or updates a savings goal
     * @param goalName name of the savings goal
     * @param targetAmount target dollar amount to save toward
     */
    public static void setSavingsGoal(String goalName, double targetAmount) {

        savingsGoals.put(goalName, targetAmount);


        System.out.println("Success: Savings goal '" + goalName + "' set to $" + targetAmount);

    }
    /**
     * Prints all transactions in chronological order by date
     */
    public static void printAllTransactions() {

        if (transactionAmounts.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }


        java.util.ArrayList<Integer> sortedIDs = new java.util.ArrayList<>(transactionAmounts.keySet());


        java.util.Collections.sort(sortedIDs);


        System.out.println("--- All Transactions ---");
        for (Integer id : sortedIDs) {
            String date = transactionDates.get(id);
            String category = transactionCategories.get(id);
            double amount = transactionAmounts.get(id);
            String description = transactionDescriptions.get(id);

            // e.g. "ID: 1 | 2025-03-01 | Food | $45.00 | Grocery run"
            System.out.println("ID: " + id + " | " + date + " | " + category + " | $" + String.format("%.2f", amount) + " | " + description);
        }
        }





}
