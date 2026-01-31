package se.lu.ics;

/**
 * JavaFX application that serves as a client for a REST API.
 * It loads the main view and initializes the user interface.
 */
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


public class App extends Application {
    
    //The main entry point of the JavaFX application.
    public static void main(String[] args) {
        launch();
    }

    /**
     * Initializes and starts the JavaFX application.
     * Loads the main FXML view and sets up the primary stage.
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
      
        // Load the main user interface layout from the FXML file
        URL location = getClass().getResource("/fxml/MainView.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(location);
        AnchorPane root = fxmlLoader.load();

        // Set up the scene with the loaded layout and display the application window
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("JavaFX - REST API Client");
        primaryStage.show();
    }
}
