package se.lu.ics.controllers;

/**
 * Controller for managing the Customers View in the JavaFX application.
 * Handles user interactions, table population, and navigation to customer details.
 */
import java.io.IOException;
import java.util.List;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import se.lu.ics.models.Customer;
import se.lu.ics.services.ApiService;

public class CustomersViewController {
    private ApiService apiService;

    @FXML
    private TableView<Customer> tableViewCustomers;
    @FXML
    private TableColumn<Customer, String> tableColumnCustNo;
    @FXML
    private TableColumn<Customer, Double> tableColumnDebt;

    /**
     * Handles row click events in the customers table.
     * Opens the customer details view on a double-click.
     */
    @FXML
    private void handleRowClick(MouseEvent event) {
        if (event.getClickCount() == 2) { // Check if the row was double-clicked
            Customer selectedCustomer = tableViewCustomers.getSelectionModel().getSelectedItem();
            if (selectedCustomer != null) {
                openCustomerDetails(selectedCustomer);
            }
        }
    }

    /**
     * Initializes the customers table by setting up column mappings.
     */
    @FXML
    public void initialize() {
        tableColumnCustNo.setCellValueFactory(new PropertyValueFactory<>("custNo"));
        tableColumnDebt.setCellValueFactory(
                cellData -> new SimpleDoubleProperty(cellData.getValue().getCustDebt()).asObject());
    }

    /**
     * Sets the API service used to fetch customer data.
     */
    public void setApiService(ApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Fetches the list of customers from the API and populates the table view.
     * Displays an error message in the console if the API service is not
     * initialized.
     */
    public void populateTableView() {
        if (apiService == null) {
            System.err.println("ApiService is not initialized!"); // Print error details to the console
            return;
        }

        tableViewCustomers.getItems().clear();
        try {
            List<Customer> customers = apiService.getCustomers();
            tableViewCustomers.getItems().addAll(customers);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles the refresh button click event.
     * Refreshes the table view by reloading customer data from the API.
     */
    @FXML
    public void handleRefreshButton(ActionEvent event) {
        populateTableView();
    }

    /**
     * Handles the "Go Back" button click event.
     * Navigates back to the main view.
     */
    @FXML
    public void handleGoBackButton(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainView.fxml"));
            AnchorPane root = loader.load();

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Opens the Customer Details view for the selected customer.
     * Passes the selected customer data to the details controller.
     */
    private void openCustomerDetails(Customer customer) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/CustomerDetailsView.fxml"));
            AnchorPane root = loader.load();

            // Pass the selected customer's details to the CustomerDetailsController
            CustomerDetailsController controller = loader.getController();
            controller.setCustomer(customer);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Customer Details");
            stage.setScene(new Scene(root));

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
