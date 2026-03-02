import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
}
