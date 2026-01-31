package se.lu.ics.controllers;

/**
 * Controller for displaying customer details in the JavaFX application.
 * Handles customer information and finance agreements.
 */
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import se.lu.ics.models.Customer;
import se.lu.ics.models.FinanceAgreement;

public class CustomerDetailsController {

    @FXML
    private TextField customerNameField;
    @FXML
    private TextField customerAgeField;
    @FXML
    private TextField customerPhoneField;
    @FXML
    private TextField totalDebtField;
    @FXML
    private TableView<FinanceAgreement> tableViewFinanceAgreements;
    @FXML
    private TableColumn<FinanceAgreement, String> tableColumnFinancingNo;
    @FXML
    private TableColumn<FinanceAgreement, Double> tableColumnTotalDebt;
    @FXML
    private Button goBackButton;

    @FXML
    private AnchorPane rootPane;

    /**
     * Initializes the finance agreements table with data bindings.
     * Set focus on the root pane to ensure keyboard navigation works correctly
     */
    @FXML
    public void initialize() {
        Platform.runLater(() -> rootPane.requestFocus());
        // Bind financing number column to FinanceAgreement model
        tableColumnFinancingNo
                .setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFinancingNo()));

        // Bind total debt column to FinanceAgreement model, ensuring null values are
        // handled
        tableColumnTotalDebt.setCellValueFactory(cellData -> {
            Double amount = cellData.getValue().getTotalPayAmount();
            return new SimpleDoubleProperty(amount != null ? amount : 0.0).asObject();
        });
    }

    /**
     * Populates the customer details view with data.
     * Displays customer information and their finance agreements.
     */
    public void setCustomer(Customer customer) {
        if (customer == null) {
            System.err.println("Customer is null, cannot populate details.");
            return;
        }
        customerNameField.setText(customer.getCustName());
        customerAgeField.setText(String.valueOf(customer.getCustAge()));
        customerPhoneField.setText(customer.getCustPhoneNo());
        totalDebtField.setText(String.valueOf(customer.getCustDebt()));

        if (customer.getFinanceAgreements() == null || customer.getFinanceAgreements().isEmpty()) {
            return;
        }

        // Clear existing entries and reload finance agreements in the table
        tableViewFinanceAgreements.getItems().clear();
        tableViewFinanceAgreements.getItems().addAll(customer.getFinanceAgreements());
        tableViewFinanceAgreements.refresh();
    }

    /**
     * Handles the "Go Back" button action.
     * Closes the customer details window.
     */
    @FXML
    private void handleGoBackButton() {
        Stage stage = (Stage) goBackButton.getScene().getWindow();
        stage.close();
    }
}