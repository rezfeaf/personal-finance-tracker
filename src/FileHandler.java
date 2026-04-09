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
     * Saves all finance manager data into CSV files.
     */
    public static void saveToCSV(FinanceManager fm, String filename) {
        try {
            PrintWriter catW = new PrintWriter(filename + "_categories.csv");
            for (Category c : fm.getCategories()) {
                catW.println(c.getName() + "," + c.getTotalSpent() + "," + c.getBudgetLimit());
            }
            catW.close();

            PrintWriter txW = new PrintWriter(filename + "_transactions.csv");
            for (Transaction t : fm.getTransactions()) {
                txW.println(t.getId() + "," + t.getAmount() + "," + t.getCategory()
                        + "," + t.getDate() + "," + t.getDescription() + "," + t.getType());
            }
            txW.close();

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
     * Loads finance data from CSV files.
     */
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
                Transaction t = new Transaction(
                        Integer.parseInt(p[0]),
                        Double.parseDouble(p[1]),
                        p[2],
                        p[3],
                        p[4],
                        TransactionType.valueOf(p[5])
                );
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