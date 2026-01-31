package se.lu.ics.controllers;

/**
 * Controller for the main view of the JavaFX application.
 * Manages navigation to different views, passing the API service where needed.
 */
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import se.lu.ics.services.ApiService;

import java.io.IOException;

public class MainViewController {
  /**
   * Switches the current scene to the specified FXML file.
   * Initializes the corresponding controller and passes the API service.
   */
  private void switchScene(String fxmlFile, ActionEvent event) {
      ApiService apiService = new ApiService("https://localhost:7214");
      
      try {
          FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/" + fxmlFile));
          AnchorPane root = loader.load();

          // Pass the API service to the controller if applicable
          Object controller = loader.getController();
          if (controller instanceof CarsViewController) {
              ((CarsViewController) controller).setApiService(apiService);
              ((CarsViewController) controller).populateTableView();
          }
          if (controller instanceof CustomersViewController) {
              ((CustomersViewController) controller).setApiService(apiService);
              ((CustomersViewController) controller).populateTableView();
          }
          if (controller instanceof FinanceAgreementsViewController) {
              ((FinanceAgreementsViewController) controller).setApiService(apiService);
              ((FinanceAgreementsViewController) controller).populateTableView();
          }

          Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
          stage.setScene(new Scene(root));
          stage.show();
      } catch (IOException e) {
          // Print error details to the console if the FXML file fails to load
          e.printStackTrace();
      }
  }

  /**
   * Handles the button click event for navigating to the Cars View.
   */
  @FXML
  private void handleButtonCars(ActionEvent event) {
      switchScene("CarsView.fxml", event);
  }

  /**
   * Handles the button click event for navigating to the Finance Agreements View.
   */
  @FXML
  private void handleButtonFinanceAgreements(ActionEvent event) {
      switchScene("FinanceAgreementView.fxml", event);
  }

  /**
   * Handles the button click event for navigating to the Customers View.
   */
  @FXML
  private void handleButtonCustomers(ActionEvent event) {
      switchScene("CustomersView.fxml", event);
  }

}
