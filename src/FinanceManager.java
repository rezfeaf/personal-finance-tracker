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

}
