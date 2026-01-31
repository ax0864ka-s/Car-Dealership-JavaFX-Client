package se.lu.ics.controllers;

/**
 * Controller for the car details view in the JavaFX application.
 * Handles the display of car details, including price and finance agreement.
 */
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import se.lu.ics.models.Car;
import se.lu.ics.models.FinanceAgreement;
import se.lu.ics.services.ApiService;

public class CarDetailsController {

    @FXML
    private TextField financeAgreementField;
    @FXML
    private TextField priceField;
    @FXML
    private Button goBackButton;

    @FXML
    private AnchorPane rootPane;

    private ApiService apiService; // API Service for fetching finance agreement

    /**
     * Sets the API service used to fetch finance agreements.
     */
    public void setApiService(ApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Populates the car details view with data from the given car.
     * Fetches and displays the finance agreement if available.
     */
    public void setCar(Car car) {
        Platform.runLater(() -> rootPane.requestFocus());
        priceField.setText(String.valueOf(car.getPrice())); // Display the car's price in the text field

        // Fetch and display the finance agreement if the car has one
        if (car.getFinanceAgreementId() != 0 && apiService != null) {
            try {
                FinanceAgreement financeAgreement = apiService.getFinanceAgreementById(car.getFinanceAgreementId());
                financeAgreementField
                        .setText(financeAgreement != null ? financeAgreement.getFinancingNo() : "No Agreement");
            } catch (IOException | InterruptedException e) {
                e.printStackTrace(); // Log error (optional)
                // Show an error popup
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Finance Agreement Error");
                alert.setContentText("Failed to fetch the finance agreement. Please try again.");
                alert.showAndWait();

                financeAgreementField.setText("Error fetching financeagreement");
            }
        } else {
            financeAgreementField.setText("No Agreement");
        }
    }

    /**
     * Handles the "Go Back" button action.
     * Closes the details window when clicked.
     */
    @FXML
    private void handleGoBackButton() {
        Stage stage = (Stage) goBackButton.getScene().getWindow();
        stage.close();
    }
}