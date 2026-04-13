/**
 * MainApp.java
 * JavaFX application entry point for the Personal Finance Tracker.
 * * @author Lucas Chow
 * @date April 2026
 * @tutorial T10
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.List;

public class MainApp extends Application {

    private static List<String> appParameters;
    private static FinanceManager startupData;

    @Override
    public void start(Stage primaryStage) throws Exception {
        appParameters = getParameters().getRaw();

        // Load data if a filename prefix is provided in the command line
        if (!appParameters.isEmpty()) {
            String prefix = appParameters.get(0);
            startupData = FileHandler.loadFromCSV(prefix);
        } else {
            startupData = new FinanceManager();
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("Personal Finance Tracker");
        primaryStage.setScene(new Scene(root, 900, 600));
        primaryStage.show();
    }

    /**
     * Provides the controller access to the data loaded at startup.
     */
    public static FinanceManager getStartupData() {
        return startupData;
    }

    public static List<String> getAppParameters() {
        return appParameters;
    }

    public static void main(String[] args) {
        launch(args);
    }
}