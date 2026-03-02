import org.junit.jupiter.api.BeforeEach;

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

}
