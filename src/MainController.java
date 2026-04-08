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
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private TextArea outputArea;

    @FXML private MenuItem menuSave;
    @FXML private MenuItem menuLoad;
    @FXML private MenuItem menuClean;
    @FXML private MenuItem menuQuit;
    @FXML private MenuItem menuAbout;

    @FXML private Button btnAllTransactions;
    @FXML private Button btnBudgetStatus;
    @FXML private Button btnCategoryBreakdown;
    @FXML private Button btnBudgetAlerts;
    @FXML private Button btnMonthlyAverage;
    @FXML private Button btnTopExpenses;
    @FXML private Button btnSavingsProgress;
    @FXML private Button btnHighSpendDays;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        print("Welcome to Personal Finance Tracker!");
        print("Use the buttons on the left to view reports.");
        print("Use ' +  Add Data…' to enter new transactions, categories, budgets, and goals.");
    }

    private void print(String text) {
        outputArea.appendText(text + "\n");
    }

    @FXML private void handleSave() { print("Save clicked (not yet implemented)"); }
    @FXML private void handleLoad() { print("Load clicked (not yet implemented)"); }
    @FXML private void handleCleanSlate() { print("Clean Slate clicked (not yet implemented)"); }
    @FXML private void handleQuit() { Platform.exit(); }

    @FXML
    private void handleAbout() {
        Alert about = new Alert(Alert.AlertType.INFORMATION);
        about.setTitle("About");
        about.setHeaderText("Personal Finance Tracker");
        about.setContentText("CPSC 233 W26 — Demo 3\nBuilt with Java 25 + JavaFX.");
        about.showAndWait();
    }

    @FXML private void handleAllTransactions() { print("All Transactions clicked"); }
    @FXML private void handleBudgetStatus() { print("Budget Status clicked"); }
    @FXML private void handleCategoryBreakdown() { print("Category Breakdown clicked"); }
    @FXML private void handleBudgetAlerts() { print("Budget Alerts clicked"); }
    @FXML private void handleMonthlyAverage() { print("Monthly Average clicked"); }
    @FXML private void handleTopExpenses() { print("Top 5 Expenses clicked"); }
    @FXML private void handleSavingsProgress() { print("Savings Progress clicked"); }
    @FXML private void handleHighSpendDays() { print("High Spend Days clicked"); }

}