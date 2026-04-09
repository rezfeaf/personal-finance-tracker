/**
 * MainApp.java
 * JavaFX application entry point for the Personal Finance Tracker.
 * Loads main.fxml and launches the primary window.
 * Exposes command-line parameters via a static getter so MainController can read them after FXML injection without needing a direct reference to the Application instance.
 *
 * @author Lucas Chow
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

    /**
     * Static copy of raw command line args so MainController can read them.
     */
    private static List<String> appParameters;

    /**
     * JavaFX entry point. Stores parameters, loads main.fxml, shows the window.
     *
     * @param primaryStage the main window stage provided by JavaFX
     * @throws Exception if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Store parameters before the controller initializes
        appParameters = getParameters().getRaw();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("Personal Finance Tracker");
        primaryStage.setScene(new Scene(root, 900, 600));
        primaryStage.setMinWidth(750);
        primaryStage.setMinHeight(500);
        primaryStage.show();
    }

    /**
     * Returns the raw command-line arguments passed to the application.
     * Returns null if the application has not started yet.
     *
     * @return list of raw argument strings or null
     */
    public static List<String> getAppParameters() {
        return appParameters;
    }

    /**
     * Main method. Passes command line arguments to JavaFX launch.
     * Usage: java MainApp [csv_prefix]
     * Example: java MainApp mydata -> loads mydata_*.csv on startup
     *
     * @param args optional CSV prefix to auto-load on launch
     */
    public static void main(String[] args) {
        launch(args);
    }
}