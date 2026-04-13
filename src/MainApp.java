/**
 * MainApp.java
 * JavaFX application entry point for the Personal Finance Tracker.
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

    private static List<String> appParameters;

    /**
     * Entry point for the JavaFX life cycle.
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        appParameters = getParameters().getRaw();


        FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));
        Parent root = loader.load();

        primaryStage.setTitle("Personal Finance Tracker");
        primaryStage.setScene(new Scene(root, 900, 600));
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);

        primaryStage.show();
    }


    /**
     * Returns the list of raw command-line arguments.
     */
    public static List<String> getAppParameters() {
        return appParameters;
    }

    /**
     * Main method supporting command-line arguments.
     * Usage: java MainApp [filename_prefix]
     */
    public static void main(String[] args) {
        launch(args);
    }
}