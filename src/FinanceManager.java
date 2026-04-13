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

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public ArrayList<Category> getCategories() {
        return categories;
    }

    public ArrayList<SavingsGoal> getSavingsGoals() {
        return savingsGoals;
    }

    public double getCurrentSavings() {
        return currentSavings;
    }

    public void setCurrentSavings(double amount) {
        currentSavings = amount;
    }

    public int getNextTransactionID() {
        return nextTransactionID;
    }

    /**
     *Added setter to allow FileHandler to sync the ID counter after loading data.
     */
    public void setNextTransactionID(int id) {
        this.nextTransactionID = id;
    }

    // -----
    // CATEGORY METHODS
    // -----

    public void addCategory(String name) {
        if (getCategoryByName(name) != null) return;
        categories.add(new Category(name));
    }

    public Category getCategoryByName(String name) {
        for (Category category : categories) {
            if (category.getName().equalsIgnoreCase(name)) return category;
        }
        return null;
    }

    // -----
    // TRANSACTION METHODS
    // -----

    public void addTransaction(double amount, String categoryName, String date, String description, TransactionType type) {
        Category category = getCategoryByName(categoryName);
        if (category == null) return;

        Transaction transaction = new Transaction(nextTransactionID, amount, categoryName, date, description, type);
        transactions.add(transaction);
        category.addSpending(amount);
        nextTransactionID++;
    }

    public void setMonthlyBudget(String categoryName, double limit) {
        Category category = getCategoryByName(categoryName);
        if (category != null) category.setBudgetLimit(limit);
    }

    public void addSavingsGoal(String name, double target) {
        savingsGoals.add(new SavingsGoal(name, target));
    }

    public void cleanSlate() {
        transactions.clear();
        for (Category category : categories) {
            category.resetSpending();
        }
        currentSavings = 0;
        nextTransactionID = 1;
    }

    @Override
    public String toString() {
        return "Transactions: " + transactions.size() + " | Savings: $" + currentSavings;
    }
}