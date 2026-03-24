import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DataTest {

    // Transaction Tests
    @Test
    public void testTransactionGetters() {
        Transaction t = new Transaction(1, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        assertEquals(1, t.getId());
        assertEquals(50.0, t.getAmount());
        assertEquals("Food", t.getCategory());
        assertEquals("2024-01-01", t.getDate());
        assertEquals("Groceries", t.getDescription());
        assertEquals(TransactionType.EXPENSE, t.getType());
    }

    @Test
    public void testTransactionEquals_SameID() {
        Transaction t1 = new Transaction(1, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        Transaction t2 = new Transaction(1, 100.0, "Rent", "2024-01-02", "Monthly", TransactionType.EXPENSE);
        assertTrue(t1.equals(t2));
    }

    @Test
    public void testTransactionEquals_DifferentID() {
        Transaction t1 = new Transaction(1, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        Transaction t2 = new Transaction(2, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        assertFalse(t1.equals(t2));
    }

    @Test
    public void testTransactionHashCode_SameID() {
        Transaction t1 = new Transaction(1, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        Transaction t2 = new Transaction(1, 100.0, "Rent", "2024-01-02", "Monthly", TransactionType.EXPENSE);
        assertEquals(t1.hashCode(), t2.hashCode());
    }

    @Test
    public void testTransactionCompareTo_HigherFirst() {
        Transaction t1 = new Transaction(1, 200.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        Transaction t2 = new Transaction(2, 50.0, "Rent", "2024-01-02", "Monthly", TransactionType.EXPENSE);
        assertTrue(t1.compareTo(t2) < 0);
    }

    @Test
    public void testTransactionGetSummary() {
        Transaction t = new Transaction(1, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        assertTrue(t.getSummary().contains("Food"));
        assertTrue(t.getSummary().contains("50.00"));
    }

    @Test
    public void testTransactionGetType() {
        Transaction t = new Transaction(1, 50.0, "Food", "2024-01-01", "Groceries", TransactionType.EXPENSE);
        assertEquals(TransactionType.EXPENSE, t.getType());
    }

    // Category Tests
    @Test
    public void testCategoryInitialValues() {
        Category c = new Category("Food");
        assertEquals(0.0, c.getTotalSpent());
        assertEquals(0.0, c.getBudgetLimit());
    }

    @Test
    public void testCategoryAddSpending() {
        Category c = new Category("Food");
        c.addSpending(50.0);
        assertEquals(50.0, c.getTotalSpent());
    }

    @Test
    public void testCategoryResetSpending() {
        Category c = new Category("Food");
        c.addSpending(100.0);
        c.resetSpending();
        assertEquals(0.0, c.getTotalSpent());
    }

    @Test
    public void testCategoryIsOverBudget_True() {
        Category c = new Category("Food");
        c.setBudgetLimit(500.0);
        c.addSpending(600.0);
        assertTrue(c.isOverBudget());
    }

    @Test
    public void testCategoryIsOverBudget_False() {
        Category c = new Category("Food");
        c.setBudgetLimit(500.0);
        c.addSpending(300.0);
        assertFalse(c.isOverBudget());
    }

    @Test
    public void testCategoryCompareTo() {
        Category c1 = new Category("Food");
        Category c2 = new Category("Rent");
        assertTrue(c1.compareTo(c2) < 0);
    }

    // FinancialItem Tests
    @Test
    public void testFinancialItemSetName() {
        Category c = new Category("Food");
        c.setName("Groceries");
        assertEquals("Groceries", c.getName());
    }

    // SavingsGoal Tests
    @Test
    public void testSavingsGoalGetters() {
        SavingsGoal g = new SavingsGoal("Vacation", 1000.0);
        assertEquals("Vacation", g.getName());
        assertEquals(1000.0, g.getTargetAmount());
    }

    @Test
    public void testSavingsGoalSetTarget() {
        SavingsGoal g = new SavingsGoal("Vacation", 1000.0);
        g.setTargetAmount(2000.0);
        assertEquals(2000.0, g.getTargetAmount());
    }
}