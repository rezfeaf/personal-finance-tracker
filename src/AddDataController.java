/**
 * AddDataController.java
 * Controller for the second window. Handles all add-data forms and validation.
 *
 * @author Abdulrehman
 * @date April 2026
 * @tutorial T10
 */

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;

public class AddDataController implements Initializable {

    // Add Category fields
    @FXML
    private TextField categoryNameField;

    // Add Transaction fields
    @FXML
    private TextField transactionAmountField;
    @FXML
    private TextField transactionCategoryField;
    @FXML
    private TextField transactionDateField;
    @FXML
    private TextField transactionDescField;
    @FXML
    private ComboBox<String> transactionTypeBox;

    // Set Budget fields
    @FXML
    private TextField budgetCategoryField;
    @FXML
    private TextField budgetLimitField;

    // Add Savings Goal fields
    @FXML
    private TextField goalNameField;
    @FXML
    private TextField goalAmountField;

    // Shared references
    private FinanceManager financeManager;
    private MainController mainController;

    /**
     * Called automatically by JavaFX after FXML injection.
     * Populates the transaction type dropdown.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        transactionTypeBox.getItems().addAll("INCOME", "EXPENSE");
        transactionTypeBox.setValue("EXPENSE");
    }

    /**
     * Checks if the data is in valid format
     * @param date
     * @return True if it is in valid format or else false
     */
    private boolean isValidDate(String date) {
        String[] parts = date.split("-");
        if (parts.length != 3) {
            return false;
        }
        if (parts[0].length() != 4 || parts[1].length() != 2 || parts[2].length() != 2) {
            return false;
        }
        try {
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);
            if (month < 1 || month > 12) return false;
            if (day < 1 || day > 31) return false;
            if (year < 1900) return false;
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

    /**
     * Sets the shared FinanceManager instance from the main controller.
     *
     * @param fm the FinanceManager to use
     */
    public void setFinanceManager(FinanceManager fm) {
        this.financeManager = fm;
    }

    /**
     * Sets the reference to the main controller so we can refresh its output.
     *
     * @param mc the MainController instance
     */
    public void setMainController(MainController mc) {
        this.mainController = mc;
    }

    /**
     * Shows an error popup with the given message.
     *
     * @param message the error message to display
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Shows a success popup with the given message.
     *
     * @param message the success message to display
     */
    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Handles the Add Category submit button.
     * Validates the field is not empty then calls FinanceManager.
     */
    @FXML
    private void handleAddCategory() {
        String name = categoryNameField.getText().trim();

        if (name.isEmpty()) {
            showError("Category name cannot be empty.");
            return;
        }

        financeManager.addCategory(name);
        showSuccess("Category " + name + " added.");
        categoryNameField.clear();
        mainController.refreshAllTransactions();
        mainController.refreshStats();
    }

    /**
     * Handles the Add Transaction submit button.
     * Validates all fields then calls FinanceManager.
     */
    @FXML
    private void handleAddTransaction() {
        String amountText = transactionAmountField.getText().trim();
        String category = transactionCategoryField.getText().trim();
        String date = transactionDateField.getText().trim();
        String description = transactionDescField.getText().trim();
        String type = transactionTypeBox.getValue();

        if (amountText.isEmpty() || category.isEmpty() || date.isEmpty() || description.isEmpty()) {
            showError("All fields must be filled in.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (NumberFormatException e) {
            showError("Amount must be a valid number.");
            return;
        }

        if (!isValidDate(date)) {
            showError("Date must be in YYYY-MM-DD format (e.g. 2026-04-08).");
            return;
        }

        if (financeManager.getCategoryByName(category) == null) {
            showError("Category '" + category + "' does not exist. Please add it first.");
            return;
        }

        financeManager.addTransaction(amount, category, date, description, TransactionType.valueOf(type));
        showSuccess("Transaction added successfully.");
        transactionAmountField.clear();
        transactionCategoryField.clear();
        transactionDateField.clear();
        transactionDescField.clear();
        transactionTypeBox.setValue("EXPENSE");
        mainController.refreshAllTransactions();
        mainController.refreshStats();
    }

    /**
     * Handles the Add Savings Goal submit button.
     * Validates fields then calls FinanceManager.
     */
    @FXML
    private void handleAddGoal() {
        String name = goalNameField.getText().trim();
        String amountText = goalAmountField.getText().trim();
        if (name.isEmpty() || amountText.isEmpty()) {
            showError("All fields must be filled in.");
            return;
        }
        double target;
        try {
            target = Double.parseDouble(amountText);

        } catch (NumberFormatException e) {
            showError("Target amount must be a valid number.");
            return;
        }
        financeManager.addSavingsGoal(name, target);
        showSuccess("Savings goal '" + name + "' added.");
        goalNameField.clear();
        goalAmountField.clear();
        mainController.refreshStats();

    }
    /**
     * Handles the Monthly Forecast button.
     * Runs the forecast and shows the result in a popup.
     */
    @FXML
    private void handleMonthlyForecast() {
        double forecast = Advanced.printMonthlyForecast(financeManager);
        if (forecast == 0.0) {
            showError("No transactions found to forecast from.");
            return;
        }

        showSuccess("Estimated monthly spending: $" + String.format("%.2f", forecast));
        mainController.refreshAllTransactions();
    }
    /**
     * Handles the Set Budget submit button.
     * Validates fields then calls FinanceManager.
     */
    @FXML
    private void handleSetBudget() {
        String category = budgetCategoryField.getText().trim();
        String limitText = budgetLimitField.getText().trim();

        if (category.isEmpty() || limitText.isEmpty()) {
            showError("All fields must be filled in.");
            return;
        }

        double limit;
        try {
            limit = Double.parseDouble(limitText);
        } catch (NumberFormatException e) {
            showError("Budget limit must be a valid number.");
            return;
        }

        if (financeManager.getCategoryByName(category) == null) {
            showError("Category '" + category + "' does not exist.");
            return;
        }

        financeManager.setMonthlyBudget(category, limit);
        showSuccess("Budget set for '" + category + "'.");
        budgetCategoryField.clear();
        budgetLimitField.clear();
    }
}