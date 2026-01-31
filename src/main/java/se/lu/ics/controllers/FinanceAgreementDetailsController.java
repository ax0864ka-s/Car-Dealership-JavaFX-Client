package se.lu.ics.controllers;

/**
 * Controller for displaying finance agreement details in the JavaFX application.
 * Handles customer details and associated cars under a finance agreement.
 */
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import se.lu.ics.models.Car;
import se.lu.ics.models.Customer;
import se.lu.ics.models.FinanceAgreement;
import se.lu.ics.services.ApiService;

public class FinanceAgreementDetailsController {

    @FXML
    private TextField customerNoField;
    @FXML
    private TextField customerNameField;
    @FXML
    private TextField customerPhoneField;

    @FXML
    private TableView<Car> tableViewCars;
    @FXML
    private TableColumn<Car, String> tableColumnRegNo;
    @FXML
    private TableColumn<Car, String> tableColumnMake;
    @FXML
    private TableColumn<Car, String> tableColumnModel;
    @FXML
    private TableColumn<Car, Double> tableColumnPrice;

    @FXML
    private Button goBackButton;

    @FXML
    private AnchorPane rootPane;

    private ApiService apiService;
    private FinanceAgreement financeAgreement;

    /**
     * Initializes the cars table by setting up column mappings.
     * Ensures the UI is ready for interaction.
     */
    @FXML
    public void initialize() {
        Platform.runLater(() -> rootPane.requestFocus());
        tableColumnRegNo
                .setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRegistrationNumber()));
        tableColumnMake.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMake()));
        tableColumnModel.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getModel()));
        tableColumnPrice
                .setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getPrice()).asObject());
    }

    /**
     * Sets the API service used to fetch customer data.
     */
    public void setApiService(ApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Populates the finance agreement details view with the provided finance
     * agreement.
     */
    public void setFinanceAgreement(FinanceAgreement financeAgreement) {
        this.financeAgreement = financeAgreement;
        populateDetails();
    }

    /**
     * Populates the UI with finance agreement and customer details.
     * Fetches customer data from the API and displays associated cars.
     */
    private void populateDetails() {
        if (financeAgreement == null)
            return;

        // Retrieve customer details using the API and display them in the UI
        try {
            if (apiService == null) {
                System.err.println("ApiService is not initialized. Cannot fetch customer details.");
                return;
            }
            Customer customer = apiService.getCustomerById(financeAgreement.getCustomerId());
            if (customer != null) {
                customerNoField.setText(customer.getCustNo());
                customerNameField.setText(customer.getCustName());
                customerPhoneField.setText(customer.getCustPhoneNo());
            }
        } catch (Exception e) {
            // Print error details to the console in case of API failure
            e.printStackTrace();
        }

        // Display the list of cars associated with the finance agreement in the table
        if (financeAgreement.getCars() != null && !financeAgreement.getCars().isEmpty()) {
            tableViewCars.getItems().setAll(financeAgreement.getCars());
            tableViewCars.refresh();
        } else {
            tableViewCars.getItems().clear(); // Clear table if no cars exist
        }
    }

    /**
     * Handles the "Go Back" button action.
     * Closes the finance agreement details window.
     */
    @FXML
    private void handleGoBackButton() {
        Stage stage = (Stage) goBackButton.getScene().getWindow();
        stage.close();
    }
}