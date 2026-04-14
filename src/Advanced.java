import java.util.HashMap;
import java.util.HashSet;

/**
 * Advanced.java
 * Forecasting and advanced analysis features for the Personal Finance Tracker.
 * Rewritten to use FinanceManager instead of old static Data fields.
 *
 * @author Lucas / Cemal
 * @date March 2026
 * @tutorial T10
 */
public class Advanced {

    /**
     * Prints progress for each savings goal.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void saving_progress(FinanceManager fm) {
        if (fm.getSavingsGoals().isEmpty()) {
            System.out.println("No savings goals set.");
            return;
        }

        for (SavingsGoal goal : fm.getSavingsGoals()) {
            double percentage = Math.min((fm.getCurrentSavings() / goal.getTargetAmount()) * 100, 100.0);
            double remaining = goal.getTargetAmount() - fm.getCurrentSavings();

            if (remaining <= 0) {
                System.out.println(goal.getName() + ": 100% | Goal reached! ($" + goal.getTargetAmount() + ")");
            } else {
                System.out.println(goal.getName()
                        + ": " + Math.round(percentage * 10.0) / 10.0 + "% | $"
                        + String.format("%.2f", remaining) + " remaining of $" + goal.getTargetAmount());
            }
        }
    }

    /**
     * Prints all transactions in the given category.
     *
     * @param categoryName the category to search for
     * @param fm the FinanceManager holding all program data
     */
    public static void categorySearch(String categoryName, FinanceManager fm) {
        if (fm.getCategoryByName(categoryName) == null) {
            System.out.println("Category not found.");
            return;
        }

        for (Transaction transaction : fm.getTransactions()) {
            if (transaction.getCategory().equalsIgnoreCase(categoryName)) {
                System.out.println(transaction.getSummary());
            }
        }
    }

    /**
     * Prints the date with the highest total spending.
     * This fixes the old bug that incorrectly guessed weekdays
     * from the day-of-month.
     *
     * @param fm the FinanceManager holding all program data
     */
    public static void printHighSpendDays(FinanceManager fm) {
        if (fm.getTransactions().isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        HashMap<String, Double> dayTotals = new HashMap<>();

        for (Transaction transaction : fm.getTransactions()) {
            // Only count expenses income on a day should not inflate the "high spend" total
            if (transaction.getType() == TransactionType.EXPENSE) {
                String date = transaction.getDate();
                dayTotals.put(date, dayTotals.getOrDefault(date, 0.0) + transaction.getAmount());
            }
        }

        if (dayTotals.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        String topDay = "";
        double max = 0.0;

        for (String day : dayTotals.keySet()) {
            if (dayTotals.get(day) > max) {
                max = dayTotals.get(day);
                topDay = day;
            }
        }

        System.out.println("Highest spending day: " + topDay + " | Total: $" + max);
    }


    /**
     * Forecasts the end-of-month spending based on average daily spending.
     *
     * @param fm the FinanceManager holding all program data
     * @return forecast total for a 30-day month
     */
    public static double printMonthlyForecast(FinanceManager fm) {
        if (fm.getTransactions().isEmpty()) {
            System.out.println("No transactions yet.");
            return 0;
        }

        double total = 0.0;
        HashSet<String> uniqueDays = new HashSet<>();

        for (Transaction transaction : fm.getTransactions()) {
            if (transaction.getType() == TransactionType.EXPENSE) {
                total += transaction.getAmount();
            }
            uniqueDays.add(transaction.getDate());
        }

        double forecast = (total / uniqueDays.size()) * 30;
        System.out.println("Monthly forecast: $" + forecast);
        return forecast;
    }
}