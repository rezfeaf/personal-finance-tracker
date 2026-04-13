/**
 * FinanceManager.java
 * Manages all financial data for the Personal Finance Tracker
 * Replaces the static Data.java with proper OO design
 * @author Lucas Chow
 * @date March 2026
 * @tutorial T10
 */

import java.util.ArrayList;
import java.util.Collections;

public class FinanceManager {

    // Final constant for monthly forecast calculation used 30 just as a standard estamate
    public static final int FORECAST_DAYS = 30;

    // Private fields - all data stored in ArrayLists of proper objects
    private ArrayList<Transaction> transactions;
    private ArrayList<Category> categories;
    private ArrayList<SavingsGoal> savingsGoals;
    private double currentSavings;
    private int nextTransactionID;

    /**
     * Constructor to initializes all empty lists and default values
     */
    public FinanceManager() {
        transactions = new ArrayList<>();
        categories = new ArrayList<>();
        savingsGoals = new ArrayList<>();
        currentSavings = 0.0;
        nextTransactionID = 1;
    }

    // -----
    // ACCESS TO A CLASS PRIVATE FIELDS (getters and setters)
    // -----

    /**
     * Returns the list of all transactions
     * @return ArrayList of Transaction objects
     */
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    /**
     * Returns the list of all categories
     * @return ArrayList of Category objects
     */
    public ArrayList<Category> getCategories() {
        return categories;
    }

    /**
     * Returns the list of all savings goals
     * @return ArrayList of SavingsGoal objects
     */
    public ArrayList<SavingsGoal> getSavingsGoals() {
        return savingsGoals;
    }

    /**
     * Returns the current savings amount
     * @return current savings as double
     */
    public double getCurrentSavings() {
        return currentSavings;
    }

    /**
     * Sets the current savings amount
     * @param amount the new savings amount
     */
    public void setCurrentSavings(double amount) {
        currentSavings = amount;
    }

    /**
     * Returns the next available transaction ID
     * @return next transaction ID as int
     */
    public int getNextTransactionID() {
        return nextTransactionID;
    }

    /**
     * Sets the next transaction ID used when loading from CSV
     * @param id the ID to set
     */
    public void setNextTransactionID(int id) {
        nextTransactionID = id;
    }

    // -----
    // CATEGORY METHODS
    // -----

    /**
     * Adds a new expense category if it does not already exist
     * @param name name of the category to add
     */
    public void addCategory(String name) {
        if (getCategoryByName(name) != null) {
            System.out.println("Error: Category '" + name + "' already exists.");
            return;
        }
        categories.add(new Category(name));
        System.out.println("Success: Category '" + name + "' added.");
    }

    /**
     * Finds and returns a category by name case insensitive
     * @param name the category name to search for
     * @return the Category object if found, null otherwise
     */
    public Category getCategoryByName(String name) {
        for (Category category : categories) {
            if (category.getName().equalsIgnoreCase(name)) {
                return category;
            }
        }
        return null;
    }

    // -----
    // TRANSACTION METHODS
    // -----

    /**
     * Adds a new transaction and updates the category spending total
     * @param amount dollar amount of the transaction
     * @param categoryName category this transaction belongs to
     * @param date date of the transaction as a String eg "2025-03-01"
     * @param description short description of the transaction
     * @param type TransactionType.INCOME or TransactionType.EXPENSE
     */
    public void addTransaction(double amount, String categoryName, String date, String description, TransactionType type) {
        Category category = getCategoryByName(categoryName);

        if (category == null) {
            System.out.println("Error: Category '" + categoryName + "' not found. Transaction cancelled.");
            return;
        }

        Transaction transaction = new Transaction(nextTransactionID, amount, categoryName, date, description, type);
        transactions.add(transaction);
        if (type == TransactionType.INCOME) {
            currentSavings+= amount;
        } else {
            category.addSpending(amount);
            currentSavings -=amount;
        }
        nextTransactionID++;

    }

    // -----
    // BUDGET METHODS
    // -----

    /**
     * Sets or updates the monthly budget limit for a category
     * @param categoryName the category to set a budget for
     * @param limit the maximum spending amount
     */
    public void setMonthlyBudget(String categoryName, double limit) {
        Category category = getCategoryByName(categoryName);

        if (category == null) {
            System.out.println("Error: Category '" + categoryName + "' not found. Budget not set.");
            return;
        }

        category.setBudgetLimit(limit);
        System.out.println("Success: Monthly budget for '" + categoryName + "' set to $" + limit);
    }


    // -----
    // SAVINGS METHODS
    // -----

    /**
     * Adds a new savings goal
     * @param name name of the savings goal
     * @param target target dollar amount to save toward
     */
    public void addSavingsGoal(String name, double target) {
        savingsGoals.add(new SavingsGoal(name, target));
        System.out.println("Success: Savings goal '" + name + "' added with target $" + target);
    }

    // -----
    // PRINT METHODS
    // -----

    /**
     * Prints all transactions sorted by amount descending
     * Uses Transaction.compareTo which sorts by amount descending
     */
    public void printAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        ArrayList<Transaction> sorted = new ArrayList<>(transactions);
        Collections.sort(sorted);
        System.out.println("--- All Transactions ---");

        for (Transaction transaction : sorted) {
            System.out.println(transaction.getSummary());
        }
    }

    /**
     * Clears all transaction data for a fresh month.
     * Prints a summary of current category totals before resetting.
     */
    public void cleanSlate() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("Summary before reset:");
        for (Category category : categories) {
            System.out.println(category.getDetails());
        }

        transactions.clear();
        for (Category category : categories) {
            category.resetSpending();
        }

        currentSavings = 0;
        nextTransactionID = 1;
        System.out.println("Monthly data reset successfully.");
    }

    /**
     * Returns a string representation of the FinanceManager state
     * @return summary string showing counts of stored data
     */
    @Override
    public String toString() {
        return "FinanceManager | Transactions: " + transactions.size()
                + " | Categories: " + categories.size()
                + " | Savings Goals: " + savingsGoals.size()
                + " | Current Savings: $" + currentSavings;
    }


}
