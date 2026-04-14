import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 * Analytics.java
 * Analytical reporting methods for the Personal Finance Tracker.
 * Rewritten to use FinanceManager instead of old static Data fields.
 *
 * @author Lucas / Cemal
 * @date March 2026
 * @tutorial T10
 *
 */
public class Analytics {

    /**
     * Prints the budget status for all categories that have a budget.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void printBudgetStatus(FinanceManager fm) {
        if (fm.getCategories().isEmpty()) {
            System.out.println("No budgets set yet.");
            return;
        }

        System.out.println("\n-- BUDGET STATUS --");
        for (Category category : fm.getCategories()) {
            if (category.hasBudget()) {
                double remaining = category.getBudgetLimit() - category.getTotalSpent();
                System.out.println(category.getName()
                        + " | Limit: $" + category.getBudgetLimit()
                        + " | Spent: $" + category.getTotalSpent()
                        + " | Remaining: $" + remaining);
            }
        }
    }

    /**
     * Prints each category as a percentage of total spending.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void printCategoryBreakdown(FinanceManager fm) {
        double grandTotal = 0.0;

        for (Category category : fm.getCategories()) {
            grandTotal += category.getTotalSpent();
        }

        if (grandTotal == 0.0) {
            System.out.println("No spending yet.");
            return;
        }

        System.out.println("\n-- CATEGORY BREAKDOWN --");
        for (Category category : fm.getCategories()) {
            double percentage =
                    Math.round((category.getTotalSpent() / grandTotal) * 1000.0) / 10.0;
            System.out.println(category.getName() + ": " + percentage + "%");
        }
    }

    /**
     * Prints all categories that are over budget.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void printBudgetAlerts(FinanceManager fm) {
        boolean anyAlerts = false;

        System.out.println("\n-- BUDGET ALERTS --");
        for (Category category : fm.getCategories()) {
            if (category.isOverBudget()) {
                double over = category.getTotalSpent() - category.getBudgetLimit();
                System.out.println("ALERT: " + category.getName()
                        + " is over budget by $" + over);
                anyAlerts = true;
            }
        }

        if (!anyAlerts) {
            System.out.println("All categories within budget.");
        }
    }

    /**
     * Prints the average daily spending based on unique transaction dates.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void printMonthlyAverage(FinanceManager fm) {
        ArrayList<Transaction> transactions = fm.getTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        double total = 0.0;
        HashSet<String> uniqueDays = new HashSet<>();

        for (Transaction transaction : transactions) {
            if (transaction.getType() == TransactionType.EXPENSE) {
                total += transaction.getAmount();
            }
            uniqueDays.add(transaction.getDate());
        }

        double average = Math.round((total / uniqueDays.size()) * 100.0) / 100.0;

        System.out.println("\n-- MONTHLY AVERAGE --");
        System.out.println("Average Daily Spending: $" + average);
        System.out.println("Based on " + uniqueDays.size() + " days.");
    }

    /**
     * Prints up to the top 5 expenses, sorted highest first.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void printTopExpenses(FinanceManager fm) {
        ArrayList<Transaction> transactions = fm.getTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        // Only include EXPENSE transactions — income should never rank as a "top expense"
        ArrayList<Transaction> expenses = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getType() == TransactionType.EXPENSE) {
                expenses.add(t);
            }
        }

        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        Collections.sort(expenses);

        int limit = Math.min(expenses.size(), 5);

        System.out.println("\n-- TOP " + limit + " EXPENSES --");
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + expenses.get(i).getSummary());
        }
    }
}