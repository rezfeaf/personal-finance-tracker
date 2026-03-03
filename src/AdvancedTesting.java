import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
public class AdvancedTesting {
    @Test
    /**
     * Unit tests for the Advanced class.
     * Specifically tests non-UI functions in the personal finance tracker.
     */
    void testPrintMonthlyForecast_MultipleDays(){
        // Clear any existing data
        Data.transactionAmounts.clear();
        Data.transactionDates.clear();
        // Add sample transaction amounts and dates
        Data.transactionAmounts.put(1,50.0);
        Data.transactionAmounts.put(2,100.0);
        Data.transactionAmounts.put(3,150.0);
        Data.transactionDates.put(1,"2025-03-01");
        Data.transactionDates.put(2,"2025-03-02");
        Data.transactionDates.put(3,"2025-03-03");
        double expected=3000.0;
        assertEquals(expected,Advanced.printMonthlyForecast());
    }

}
