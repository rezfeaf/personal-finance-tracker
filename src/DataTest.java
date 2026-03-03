import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataTest {

    // Clear all shared static data before each test
    @BeforeEach
    void setUp() {
        Data.categories.clear();
        Data.budgets.clear();
        Data.savingsGoals.clear();
        Data.transactionAmounts.clear();
        Data.transactionCategories.clear();
        Data.transactionDates.clear();
        Data.transactionDescriptions.clear();
        Data.nextTransactionID = 1;
        Data.currentSavings = 0.0;
    }

    /**
     * Test adding a new category successfully
     */
    @Test
    void testAddCategory_Success() {
        Data.addCategory("Food");

        assertTrue(Data.categories.containsKey("Food"));
        assertEquals(0.0, Data.categories.get("Food"));
    }

}