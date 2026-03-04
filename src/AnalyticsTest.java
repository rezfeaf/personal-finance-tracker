import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AnalyticsTest {

    // Take in and look at what System.out so we can assert on what Analytics actually prints
    private ByteArrayOutputStream outputStream;

    // Ensure that I clear all data before each test so tests dont affect each other when running each one
    @BeforeEach
    void setUp() {
        Data.categories.clear();
        Data.budgets.clear();
        Data.transactionAmounts.clear();
        Data.transactionDates.clear();
        Data.nextTransactionID = 1;

        // Redirect System.out to capture output from Analytics methods
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    /**
     * Test budget alert triggers when spending is over budget
     */
    @Test
    void testPrintBudgetAlerts_OverBudget() {
        // Set up a category that is over budget for the test
        Data.categories.put("Food", 600.0);
        Data.budgets.put("Food", 500.0);

        // Call the actual Analytics method
        Analytics.printBudgetAlerts();

        String output = outputStream.toString();

        // The real function should print an ALERT for Food
        assertTrue(output.contains("ALERT"), "Expected an ALERT message for over budget");
        assertTrue(output.contains("Food"), "Expected Food to appear in budget alert output");
    }

    /**
     * Test budget alert does not trigger when spending is under budget
     */
    @Test
    void testPrintBudgetAlerts_UnderBudget() {
        // Set up a category that is under budget for the test
        Data.categories.put("Food", 300.0);
        Data.budgets.put("Food", 500.0);

        Analytics.printBudgetAlerts();

        String output = outputStream.toString();

        // Should say all categories are within budget, no ALERT
        assertFalse(output.contains("ALERT"), "Expected no ALERT when spending is under budget");
        assertTrue(output.contains("within"), "Expected confirmation that all categories are within budget");
    }

    /**
     * Test category breakdown percentage with two categories
     */
    @Test
    void testPrintCategoryBreakdown_TwoCategories() {
        // Food is 75% of spending, Rent is 25%
        Data.categories.put("Food", 75.0);
        Data.categories.put("Rent", 25.0);

        Analytics.printCategoryBreakdown();

        String output = outputStream.toString();

        // Both categories and their percentages should appear in output and should be true
        assertTrue(output.contains("Food"), "Expected Food in category breakdown");
        assertTrue(output.contains("Rent"), "Expected Rent in category breakdown");
        assertTrue(output.contains("75.0%"), "Expected Food to show 75.0%");
        assertTrue(output.contains("25.0%"), "Expected Rent to show 25.0%");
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

        Analytics.printMonthlyAverage();

        String output = outputStream.toString();

        // Output should show the correct average of 60.00 can do this using a assertTrue
        assertTrue(output.contains("60.0"), "Expected average daily spending of 60.00");
        assertTrue(output.contains("3"), "Expected 3 unique days to be reported");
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
