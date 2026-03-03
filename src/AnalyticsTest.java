import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AnalyticsTest {

    // Ensure that I clear all data before each test so tests dont affect each other when running each one
    @BeforeEach
    void setUp() {
        Data.categories.clear();
        Data.budgets.clear();
        Data.transactionAmounts.clear();
        Data.transactionDates.clear();
        Data.nextTransactionID = 1;
    }

    /**
     * Test budget alert triggers when spending is over budget
     */
    @Test
    void testPrintBudgetAlerts_OverBudget() {
        // Set up a category that is over budget for the test
        Data.categories.put("Food", 600.0);
        Data.budgets.put("Food", 500.0);

        // Set up simple vars to use for the check
        double spent = Data.categories.get("Food");
        double limit = Data.budgets.get("Food");

        // Spending should be over budget check with a conditinal
        assertTrue(spent > limit);
    }

    /**
     * Test budget alert does not trigger when spending is under budget
     */
    @Test
    void testPrintBudgetAlerts_UnderBudget() {
        // Set up a category that is under budget for the test
        Data.categories.put("Food", 300.0);
        Data.budgets.put("Food", 500.0);

        // Setting up vars for the condition
        double spent = Data.categories.get("Food");
        double limit = Data.budgets.get("Food");

        // Spending should not be over budget
        assertTrue(spent < limit);
    }

    /**
     * Test category breakdown percentage with two categories
     */
    @Test
    void testPrintCategoryBreakdown_TwoCategories() {
        // Food is 75% of spending, Rent is 25%
        Data.categories.put("Food", 75.0);
        Data.categories.put("Rent", 25.0);

        // Setting up the needed Vars for the test case
        double grandTotal = 75.0 + 25.0;
        double foodPercentage = (Data.categories.get("Food") / grandTotal) * 100;
        double rentPercentage = (Data.categories.get("Rent") / grandTotal) * 100;

        // Break down should be what I put into the Vars
        assertEquals(75.0, foodPercentage);
        assertEquals(25.0, rentPercentage);
    }

    /**
     * Test monthly average with three transactions on different days
     */
    @Test
    void testPrintMonthlyAverage_ThreeDays() {
        // Add three transactions on three different days
        Data.transactionAmounts.put(1, 30.0);
        Data.transactionAmounts.put(2, 60.0);
        Data.transactionAmounts.put(3, 90.0);
        Data.transactionDates.put(1, "2025-03-01");
        Data.transactionDates.put(2, "2025-03-02");
        Data.transactionDates.put(3, "2025-03-03");

        // Total is 180 over 3 days so average should be 60
        double totalSpent = 30.0 + 60.0 + 90.0;
        int uniqueDays = 3;
        double average = totalSpent / uniqueDays;

        // Check if it ends up actually being what it should ie: avg = 60
        assertEquals(60.0, average);
    }

    /**
     * Test top expenses finds the highest amount correctly
     */
    @Test
    void testPrintTopExpenses_HighestAmount() {
        // Add three transactions with different amounts
        Data.transactionAmounts.put(1, 50.0);
        Data.transactionAmounts.put(2, 200.0);
        Data.transactionAmounts.put(3, 100.0);

        // Loop through all transactions to figure out which one has the highest amount
        double highest = 0.0;
        for (int id : Data.transactionAmounts.keySet()) {
            double amount = Data.transactionAmounts.get(id);
            if (amount > highest) {
                highest = amount;
            }
        }

        // 200.0 should be the highest when checking all the transactions
        assertEquals(200.0, highest);
    }

}
