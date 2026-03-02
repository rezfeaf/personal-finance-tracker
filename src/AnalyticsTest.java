import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        // TODO: put a category into Data.categories with amount OVER the budget limit
        // TODO: put the same category into Data.budgets with a lower limit
        // TODO: get spent and limit from the HashMaps
        // TODO: assertTrue that spent > limit
    }
}
