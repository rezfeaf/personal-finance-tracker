import java.io.*;

/**
 * Handles saving and loading finance data into CSV files.
 *
 * @author Cemal
 * @date March 2026
 * @tutorial T10
 */
public class FileHandler {

    /**
     * Saves all finance manager data into separate CSV files.
     */
    public static void saveToCSV(FinanceManager fm, String filename) {
        try {
            // Write all category data to the categories CSV file
            PrintWriter catW = new PrintWriter(filename + "_categories.csv");
            for (Category c : fm.getCategories()) {
                catW.println(c.getName() + "," + c.getTotalSpent() + "," + c.getBudgetLimit());
            }
            catW.close();

            // Write all transaction data to the transactions CSV file
            PrintWriter txW = new PrintWriter(filename + "_transactions.csv");
            for (Transaction t : fm.getTransactions()) {
                txW.println(t.getId() + "," + t.getAmount() + "," + t.getCategory()
                        + "," + t.getDate() + "," + t.getDescription() + "," + t.getType());
            }
            txW.close();

            // Write all savings goal data to the savings CSV file
            PrintWriter savW = new PrintWriter(filename + "_savings.csv");
            for (SavingsGoal g : fm.getSavingsGoals()) {
                savW.println(g.getName() + "," + g.getTargetAmount());
            }
            savW.close();

            System.out.println("Saved to " + filename + "_*.csv");

        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    /**
     * Loads finance data from CSV files and synchronizes the transaction ID counter.
     */
    public static FinanceManager loadFromCSV(String filename) {
        FinanceManager fm = new FinanceManager();
        int maxId = 0;

        try {
            // Read category data from the categories CSV file
            BufferedReader catR = new BufferedReader(new FileReader(filename + "_categories.csv"));
            String line;
            while ((line = catR.readLine()) != null) {
                String[] p = line.split(",");
                Category c = new Category(p[0]);
                c.addSpending(Double.parseDouble(p[1]));
                c.setBudgetLimit(Double.parseDouble(p[2]));
                fm.getCategories().add(c);
            }
            catR.close();

            // Read transaction data and update the max ID found to fix the ID sequence bug
            BufferedReader txR = new BufferedReader(new FileReader(filename + "_transactions.csv"));
            while ((line = txR.readLine()) != null) {
                String[] p = line.split(",");
                int currentId = Integer.parseInt(p[0]);
                if (currentId > maxId) maxId = currentId;

                Transaction t = new Transaction(currentId, Double.parseDouble(p[1]), p[2], p[3], p[4],
                        TransactionType.valueOf(p[5]));
                fm.getTransactions().add(t);
            }
            txR.close();

            // Recalculate current savings after loading transactions
            double balance = 0.0;
            for (Transaction t : fm.getTransactions()) {
                if (t.getType() == TransactionType.INCOME) {
                    balance += t.getAmount();
                } else {
                    balance -= t.getAmount();
                }
            }
            fm.setCurrentSavings(balance);

            // Set the next ID to continue from the highest loaded ID
            fm.setNextTransactionID(maxId + 1);

            // Read savings goal data from the savings CSV file
            BufferedReader savR = new BufferedReader(new FileReader(filename + "_savings.csv"));
            while ((line = savR.readLine()) != null) {
                String[] p = line.split(",");
                fm.addSavingsGoal(p[0], Double.parseDouble(p[1]));
            }
            savR.close();

            System.out.println("Loaded from " + filename + "_*.csv");

        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
        }

        return fm;
    }
}