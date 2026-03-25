import java.io.*;

/**
 * Handles saving finance data into CSV files.
 * Creates separate files for categories, transactions, and savings goals.
 */
public class FileHandler {

    /**
     * Saves all finance manager data into CSV files using the given filename prefix.
     *
     * @param fm the finance manager containing categories, transactions, and savings goals
     * @param filename the base name used for the CSV files
     */
    public static void saveToCSV(FinanceManager fm, String filename) {
        try {
            // Write all category data to the categories CSV file
            PrintWriter catW = new PrintWriter(filename + "_categories.csv");
            for (Category c : fm.getCategories())
                catW.println(c.getName() + "," + c.getTotalSpent() + "," + c.getBudgetLimit());
            catW.close();

            // Write all transaction data to the transactions CSV file
            PrintWriter txW = new PrintWriter(filename + "_transactions.csv");
            for (Transaction t : fm.getTransactions())
                txW.println(t.getId() + "," + t.getAmount() + "," + t.getCategory()
                        + "," + t.getDate() + "," + t.getDescription() + "," + t.getType());
            txW.close();

            // Write all savings goal data to the savings CSV file
            PrintWriter savW = new PrintWriter(filename + "_savings.csv");
            for (SavingsGoal g : fm.getSavingsGoals())
                savW.println(g.getName() + "," + g.getTargetAmount());
            savW.close();

            // Confirm that the files were saved successfully
            System.out.println("Saved to " + filename + "_*.csv");
        } catch (IOException e) {
            // Print an error message if saving fails
            System.out.println("Save error: " + e.getMessage());
        }
    }
    /**
     * Loads finance data from CSV files using the given filename prefix.
     * Rebuilds and returns a FinanceManager object from the saved files.
     *
     * @param filename the base name used for the CSV files
     * @return a FinanceManager containing the loaded data
     */
    public static FinanceManager loadFromCSV(String filename) {
        // Create a new finance manager to store the loaded data
        FinanceManager fm = new FinanceManager();

        try {
            // Read category data from the categories CSV file
            BufferedReader catR = new BufferedReader(
                    new FileReader(filename + "_categories.csv"));
            String line;

            // Rebuild each category and add it to the finance manager
            while ((line = catR.readLine()) != null) {
                String[] p = line.split(",");
                Category c = new Category(p[0]);
                c.addSpending(Double.parseDouble(p[1]));
                c.setBudgetLimit(Double.parseDouble(p[2]));
                fm.getCategories().add(c);
            }
            catR.close();

            // Read transaction data from the transactions CSV file
            BufferedReader txR = new BufferedReader(
                    new FileReader(filename + "_transactions.csv"));

            // Rebuild each transaction and add it to the finance manager
            while ((line = txR.readLine()) != null) {
                String[] p = line.split(",");
                Transaction t = new Transaction(Integer.parseInt(p[0]),
                        Double.parseDouble(p[1]), p[2], p[3], p[4],
                        TransactionType.valueOf(p[5]));
                fm.getTransactions().add(t);
            }
            txR.close();

            // Read savings goal data from the savings CSV file
            BufferedReader savR = new BufferedReader(
                    new FileReader(filename + "_savings.csv"));

            // Rebuild each savings goal and add it to the finance manager
            while ((line = savR.readLine()) != null) {
                String[] p = line.split(",");
                fm.addSavingsGoal(p[0], Double.parseDouble(p[1]));
            }
            savR.close();

            // Confirm that the files were loaded successfully
            System.out.println("Loaded from " + filename + "_*.csv");
        } catch (IOException e) {
            // Print an error message if loading fails
            System.out.println("Load error: " + e.getMessage());
        }

        return fm;
    }
    public static FinanceManager loadFromCSV(String filename) {
        FinanceManager fm = new FinanceManager();
        try {
            BufferedReader catR = new BufferedReader(
                    new FileReader(filename + "_categories.csv"));
            String line;
            while ((line = catR.readLine()) != null) {
                String[] p = line.split(",");
                Category c = new Category(p[0]);
                c.addSpending(Double.parseDouble(p[1]));
                c.setBudgetLimit(Double.parseDouble(p[2]));
                fm.getCategories().add(c);
            }
            catR.close();

            BufferedReader txR = new BufferedReader(
                    new FileReader(filename + "_transactions.csv"));
            while ((line = txR.readLine()) != null) {
                String[] p = line.split(",");
                Transaction t = new Transaction(Integer.parseInt(p[0]),
                        Double.parseDouble(p[1]), p[2], p[3], p[4],
                        TransactionType.valueOf(p[5]));
                fm.getTransactions().add(t);
            }
            txR.close();

            BufferedReader savR = new BufferedReader(
                    new FileReader(filename + "_savings.csv"));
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


