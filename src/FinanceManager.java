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

    public static final int FORECAST_DAYS = 30;

    private ArrayList<Transaction> transactions;
    private ArrayList<Category> categories;
    private ArrayList<SavingsGoal> savingsGoals;
    private double currentSavings;
    private int nextTransactionID;

    public FinanceManager() {
        transactions = new ArrayList<>();
        categories = new ArrayList<>();
        savingsGoals = new ArrayList<>();
        currentSavings = 0.0;
        nextTransactionID = 1;
    }

    public ArrayList<Transaction> getTransactions() { return transactions; }
    public ArrayList<Category> getCategories() { return categories; }
    public ArrayList<SavingsGoal> getSavingsGoals() { return savingsGoals; }
    public double getCurrentSavings() { return currentSavings; }
    public void setCurrentSavings(double amount) { currentSavings = amount; }
    public int getNextTransactionID() { return nextTransactionID; }

    /**
     * BUG FIX: Added setter to allow FileHandler to sync the ID counter after loading data.
     */
    public void setNextTransactionID(int id) {
        this.nextTransactionID = id;
    }

    /**
     *Created this method to ensure currentSavings updates correctly when new funds are added.
     */
    public void addToSavings(double amount) {
        this.currentSavings += amount;
    }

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