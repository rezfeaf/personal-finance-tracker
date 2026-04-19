/**
 * MainController.java
 * Event driven controller for the main JavaFX window.
 *
 * @author Lucas Chow
 * @date April 2026
 * @tutorial T10
 */

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    // FXML injected controls

    /** Large read-only text area in the centre of the window. */
    @FXML private TextArea outputArea;

    /** Search field for the category search feature. */
    @FXML private TextField categorySearchField;

    // Stats bar items
    @FXML private Label statBalance;
    @FXML private Label statExpenses;
    @FXML private Label statTransactions;
    @FXML private Label statGoals;

    // Menu items
    @FXML private MenuItem menuSave;
    @FXML private MenuItem menuLoad;
    @FXML private MenuItem menuClean;
    @FXML private MenuItem menuQuit;
    @FXML private MenuItem menuAbout;

    // View buttons
    @FXML private Button btnAllTransactions;
    @FXML private Button btnBudgetStatus;
    @FXML private Button btnCategoryBreakdown;
    @FXML private Button btnBudgetAlerts;
    @FXML private Button btnMonthlyAverage;
    @FXML private Button btnTopExpenses;
    @FXML private Button btnSavingsProgress;
    @FXML private Button btnHighSpendDays;



    // Shared application state

    /**
     * Shared FinanceManager instance. Person 2's AddDataController writes to
     * this same object; Person 3 wires file I/O through it.
     */
    private FinanceManager financeManager;



    // Initializable

    /**
     * Called automatically by JavaFX after FXML injection.
     * Creates the FinanceManager and checks for a command-line startup arg.
     *
     * @param location  unused
     * @param resources unused
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        financeManager = new FinanceManager();
        print("Welcome to ALC Finance || A Personal Finance Tracker");
        print("Use the buttons on the left to view reports.");
        print("Use ' +  Add Data…' to enter new transactions, categories, budgets, and goals.");
        print("");

        // Check for command-line startup argument (loads CSV automatically)
        checkCommandLineArg();


        // Initialise the stats bar with zero values
        refreshStats();
    }

    /**
     * If the application was launched with a CSV prefix argument, load it now.
     * This satisfies the rubric requirement for command-line startup loading.
     */
    private void checkCommandLineArg() {
        List<String> args = MainApp.getAppParameters();
        if (args != null && !args.isEmpty()) {
            String prefix = args.getFirst();
            financeManager = FileHandler.loadFromCSV(prefix);
            print("Auto-loaded data from: " + prefix + "_*.csv");
            refreshAllTransactions();
        }
    }



    // Helpers

    /**
     * Appends a line of text to the output area.
     *
     * @param text the line to append
     */
    private void print(String text) {
        outputArea.appendText(text + "\n");
    }

    /**
     * Clears the output area and prints a section header.
     *
     * @param title the heading to display
     */
    private void printHeader(String title) {
        outputArea.clear();
        print("--------------------------------------");
        print("           " + title);
        print("--------------------------------------");
    }

    /**
     * Returns the shared FinanceManager so other controllers can access it.
     *
     * @return the FinanceManager instance
     */
    public FinanceManager getFinanceManager() {
        return financeManager;
    }

    /**
     * Refreshes the All Transactions view in the output area.
     * Called after a load or add operation so the display stays current.
     */
    public void refreshAllTransactions() {
        printHeader("All Transactions");
        if (financeManager.getTransactions().isEmpty()) {
            print("No transactions recorded yet.");
            return;
        }
        for (Transaction t : financeManager.getTransactions()) {
            print(t.getSummary());
        }
        refreshStats();
    }


    /**
     Refreshes the stats bar labels with current FinanceManager totals.
     Called after any data change so numbers stay live.
     */
    public void refreshStats() {
        double balance = financeManager.getCurrentSavings();
        double expenses = 0.0;
        for (Transaction t : financeManager.getTransactions()) {
            if (t.getType() == TransactionType.EXPENSE) {
                expenses += t.getAmount();
            }
        }

        int txCount = financeManager.getTransactions().size();
        int goalCount = financeManager.getSavingsGoals().size();

        statBalance.setText("Balance: $" + String.format("%.2f", balance));
        statExpenses.setText("Expenses: $" + String.format("%.2f", expenses));
        statTransactions.setText("Transactions: " + txCount);
        statGoals.setText("Goals: " + goalCount);

        if (balance < 0) {
            statBalance.setStyle("-fx-text-fill: #ef233c; -fx-font-weight: bold;");
        } else {
            statBalance.setStyle("-fx-text-fill: #1D9E75; -fx-font-weight: bold;");
        }
    }


    // Menu Bar Handlers

    /**
     * Opens a file-chooser dialog so the user can pick a CSV prefix to save to.
     * Delegates actual writing to FileHandler.
     */
    @FXML
    private void handleSave() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save Finance Data");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("CSV prefix (pick any location)", "*.*"));
        File file = chooser.showSaveDialog(outputArea.getScene().getWindow());

        if (file != null) {
            // Strip extension — FileHandler adds its own suffixes
            String prefix = file.getAbsolutePath().replaceAll("\\.[^.]+$", "");
            FileHandler.saveToCSV(financeManager, prefix);

            // Confirm save was successful
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Saved");
            alert.setHeaderText(null);
            alert.setContentText("Data saved to:\n" + prefix + "_*.csv");
            alert.showAndWait();

            print("Data saved to: " + prefix + "_*.csv");
        }
    }

    /**
     * Opens a file-chooser dialog so the user can pick a CSV prefix to load from.
     * After loading, refreshes the output area with the new transaction list.
     */
    @FXML
    private void handleLoad() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Load Finance Data");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV files", "*.csv"));
        File file = chooser.showOpenDialog(outputArea.getScene().getWindow());

        if (file != null) {
            // Derive prefix by stripping known suffixes FileHandler appends
            String path = file.getAbsolutePath();
            String prefix = path
                    .replaceAll("_categories\\.csv$", "")
                    .replaceAll("_transactions\\.csv$", "")
                    .replaceAll("_savings\\.csv$", "")
                    .replaceAll("\\.csv$", "");

            financeManager = FileHandler.loadFromCSV(prefix);

            // Confirm load was successful
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Loaded");
            alert.setHeaderText(null);
            alert.setContentText("Data loaded from:\n" + prefix + "_*.csv");
            alert.showAndWait();

            refreshAllTransactions();
        }
    }

    /**
     * Triggers a clean-slate reset with a confirmation dialog.
     * The actual reset is performed by FinanceManager.cleanSlate().
     */
    @FXML
    private void handleCleanSlate() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Clean Slate");
        confirm.setHeaderText("Reset all monthly data?");
        confirm.setContentText("This will clear all transactions and reset category totals.\nThis cannot be undone.");

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                financeManager.cleanSlate();
                printHeader("Clean Slate");
                print("All monthly data has been reset.");
                refreshStats();
            }
        });
    }

    /**
     * Quits the application cleanly.
     */
    @FXML
    private void handleQuit() {
        Platform.exit();
    }

    /**
     * Shows a brief About dialog with project information.
     */
    @FXML
    private void handleAbout() {
        Alert about = new Alert(Alert.AlertType.INFORMATION);
        about.setTitle("About");
        about.setHeaderText("Personal Finance Tracker");
        about.setContentText("""
                CPSC 233 W26 Demo 3
                ALC Finance
                Track your income, expenses, budgets, and savings goals.
                
                Built with Java 25 + JavaFX.
                
                Made by: Lucas, Cemal & Abdul
                
                Contact Info:
                Lucas.Chow@ucalagry.ca
                jamal.akcay@ucalgary.ca
                abdulrehman.hamid1@ucalgary.ca
                
                """);
        about.showAndWait();
    }



    // View Button Handlers

    /**
     * Displays all transactions in the output area.
     */
    @FXML
    private void handleAllTransactions() {
        printHeader("All Transactions");
        // Show a message if no transactions have been recorded yet
        if (financeManager.getTransactions().isEmpty()) {
            print("No transactions recorded yet.");
            return;
        }
        captureAndPrint(() -> financeManager.printAllTransactions());
    }

    /**
     * Displays the budget status for all categories that have a budget set.
     */
    @FXML
    private void handleBudgetStatus() {
        printHeader("Budget Status");
        captureAndPrint(() -> Analytics.printBudgetStatus(financeManager));
    }

    /**
     * Displays each category as a percentage of total spending.
     */
    @FXML
    private void handleCategoryBreakdown() {
        printHeader("Category Breakdown");
        captureAndPrint(() -> Analytics.printCategoryBreakdown(financeManager));
    }

    /**
     * Displays all categories that are over their budget limit.
     */
    @FXML
    private void handleBudgetAlerts() {
        printHeader("Budget Alerts");
        captureAndPrint(() -> Analytics.printBudgetAlerts(financeManager));
    }

    /**
     * Displays the average daily spending across all recorded transaction dates.
     */
    @FXML
    private void handleMonthlyAverage() {
        printHeader("Monthly Average");
        captureAndPrint(() -> Analytics.printMonthlyAverage(financeManager));
    }

    /**
     * Displays the top five expenses by amount.
     */
    @FXML
    private void handleTopExpenses() {
        printHeader("Top 5 Expenses");
        captureAndPrint(() -> Analytics.printTopExpenses(financeManager));
    }

    /**
     * Displays savings progress for each goal stored in the FinanceManager.
     */
    @FXML
    private void handleSavingsProgress() {
        printHeader("Savings Progress");
        captureAndPrint(() -> Advanced.saving_progress(financeManager));
    }

    /**
     * Displays the date with the highest total spending across all transactions.
     */
    @FXML
    private void handleHighSpendDays() {
        printHeader("High Spend Days");
        captureAndPrint(() -> Advanced.printHighSpendDays(financeManager));
    }

    /**
     * Searches all transactions belonging to the category typed in the search field.
     * Shows an error popup if the field is empty.
     */
    @FXML
    private void handleCategorySearch() {
        String query = categorySearchField.getText().trim();

        // Validate input show popup if the search field is empty
        if (query.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Empty Search");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a category name to search.");
            alert.showAndWait();
            return;
        }
        printHeader("Category Search: " + query);
        captureAndPrint(() -> Advanced.categorySearch(query, financeManager));
    }

    /**
     * Clears the output TextArea.
     */
    @FXML
    private void handleClearOutput() {
        outputArea.clear();
    }



    // Second Window Launcher

    /**
     * Opens the Add Data second window (addData.fxml).
     * Passes a reference to this controller so AddDataController can call
     * back to refreshAllTransactions() after data is added.
     */
    @FXML
    private void handleOpenAddData() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addData.fxml"));
            Parent root = loader.load();

            // Give the second controller access to the shared FinanceManager
            // and a back-reference so it can refresh the main view after adding data
            AddDataController addCtrl = loader.getController();
            addCtrl.setFinanceManager(financeManager);
            addCtrl.setMainController(this);

            Stage stage = new Stage();
            stage.setTitle("Add Data");
            stage.setScene(new Scene(root, 520, 480));
            stage.setMinWidth(400);
            stage.setMinHeight(380);
            stage.show();

        } catch (IOException e) {
            // Show error popup if the second window fails to open
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Window Error");
            alert.setHeaderText(null);
            alert.setContentText("Could not open Add Data window:\n" + e.getMessage());
            alert.showAndWait();
        }
    }



    // Output Capture Utility

    /**
     * Redirects System.out to the TextArea for the duration of the given Runnable, then restores the original stream.
     * This lets the existing Analytics / Advanced / FinanceManager methods (which all print to System.out) display their output in the GUI without any changes to the backend code.
     *
     * @param action the backend call to run while output is captured
     */
    private void captureAndPrint(Runnable action) {
        java.io.PrintStream original = System.out;
        java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(buffer));

        try {
            action.run();
        } finally {
            System.out.flush();
            System.setOut(original);
        }

        String result = buffer.toString();
        if (result.isBlank()) {
            print("(no output)");
        } else {
            print(result.stripTrailing());
        }
    }

}