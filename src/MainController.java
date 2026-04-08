/**
 * MainController.java
 * Event driven controller for the main JavaFX window.
 *
 * @author Lucas Chow
 * @date April 2026
 * @tutorial T10
 */

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private TextArea outputArea;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        print("Welcome to Personal Finance Tracker!");
        print("Use the buttons on the left to view reports.");
        print("Use ' + Add Data…' to enter new transactions, categories, budgets, and goals.");
    }

    private void print(String text) {
        outputArea.appendText(text + "\n");
    }
}