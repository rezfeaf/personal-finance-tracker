/**
 * FinanceManager.java
 * Manages all financial data for the Personal Finance Tracker
 * Replaces the static Data.java with proper OO design
 * @author Lucas Chow - Cemal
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


    /** Returns the list of all transactions */
    public ArrayList<Transaction> getTransactions() { return transactions; }

    /** Returns the list of all categories */
    public ArrayList<Category> getCategories() { return categories; }

    /** Returns the list of all savings goals */
    public ArrayList<SavingsGoal> getSavingsGoals() { return savingsGoals; }

    /** Returns the current savings amount */
    public double getCurrentSavings() { return currentSavings; }

    /** Sets the current savings amount @param amount the new value */
    public void setCurrentSavings(double amount) { currentSavings = amount; }

    /** Returns the next available transaction ID */
    public int getNextTransactionID() { return nextTransactionID; }

    /** Sets the next transaction ID, used after loading from CSV @param id the ID to set */
    public void setNextTransactionID(int id) {
        this.nextTransactionID = id;
    }

    /** Adds the given amount to currentSavings @param amount the amount to add */
    public void addToSavings(double amount) {
        this.currentSavings += amount;
    }

    /** Adds a new category if it does not already exist @param name the category name */
    public void addCategory(String name) {
        if (getCategoryByName(name) != null) return;
        categories.add(new Category(name));
    }

    /** Finds a category by name caseinsensitive Returns null if not found @param name the name */
    public Category getCategoryByName(String name) {
        for (Category category : categories) {
            if (category.getName().equalsIgnoreCase(name)) return category;
        }
        return null;
    }

    /**
     * Adds a transaction and updates category spending increments savings for INCOME type
     * @param amount transaction amount
     * @param categoryName category this belongs to
     * @param date date as YYYY-MM-DD
     * @param description short description
     * @param type INCOME or EXPENSE
     */
    public void addTransaction(double amount, String categoryName, String date, String description, TransactionType type) {
        Category category = getCategoryByName(categoryName);
        if (category == null) return;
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

    /** Sets the monthly budget limit for a category @param categoryName target @param limit the limit */
    public void setMonthlyBudget(String categoryName, double limit) {
        Category category = getCategoryByName(categoryName);
        if (category != null) category.setBudgetLimit(limit);
    }

    /** Adds a new savings goal @param name goal name @param target target amount */
    public void addSavingsGoal(String name, double target) {
        savingsGoals.add(new SavingsGoal(name, target));
    }

    /**
     * Prints all transactions sorted by amount descending.
     * Uses Transaction.compareTo which sorts by amount descending.
     */
    public void printAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        ArrayList<Transaction> sorted = new ArrayList<>(transactions);
        Collections.sort(sorted);
        System.out.println("--- All Transactions ---");
        for (Transaction t : sorted) {
            System.out.println(t.getSummary());
        }
    }

    /**
     * Updated to ensure transaction counter and savings reset completely for a fresh month.
     */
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
