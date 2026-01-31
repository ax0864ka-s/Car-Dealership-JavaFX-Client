package se.lu.ics.controllers;

/**
 * Controller for managing the Cars View in the JavaFX application.
 * Handles user interactions, table population, and navigation to car details.
 */
import java.io.IOException;
import java.util.List;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import se.lu.ics.models.Car;
import se.lu.ics.models.Customer;
import se.lu.ics.models.FinanceAgreement;
import se.lu.ics.services.ApiService;

public class CarsViewController {
    private ApiService apiService;

    @FXML
    private TableView<Car> tableViewCars;
    @FXML
    private TableColumn<Car, String> tableColumnRegNo;
    @FXML
    private TableColumn<Car, String> tableColumnMake;
    @FXML
    private TableColumn<Car, String> tableColumnModel;

    /**
     * Handles row click events in the cars table.
     * Opens the car details view on a double-click.
     */
    @FXML
    private void handleRowClick(MouseEvent event) {
        // Check if the row was double-clicked
        if (event.getClickCount() == 2) {
            Car selectedcar = tableViewCars.getSelectionModel().getSelectedItem();
            if (selectedcar != null) {
                openCarDetails(selectedcar);
            }
        }
    }

    // Initializes the cars table by setting up column mappings.
    public void initialize() {
        tableColumnRegNo.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        tableColumnMake.setCellValueFactory(new PropertyValueFactory<>("make"));
        tableColumnModel.setCellValueFactory(new PropertyValueFactory<>("model"));
    }

    // Sets the API service used to fetch car and finance agreement data.
    public void setApiService(ApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Fetches the list of cars from the API and populates the table view.
     * Displays an error message in the console if the API service is not
     * initialized.
     */
    public void populateTableView() {
        if (apiService == null) {
            System.err.println("ApiService is not initialized!");
            return;
        }

        tableViewCars.getItems().clear();
        try {
            List<Car> cars = apiService.getCars();
            tableViewCars.getItems().addAll(cars);
        } catch (Exception e) {
            e.printStackTrace(); // Print error details to the console if an exception occurs
        }
    }

    /**
     * Handles the refresh button click event.
     * Refreshes the table view by reloading car data from the API.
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
     * Opens the Car Details view for the selected car.
     * Passes the selected car data and API service to the details controller.
     */
    private void openCarDetails(Car car) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/CarDetailsView.fxml"));
            AnchorPane root = loader.load();

            // Pass the API service to the CarDetailsController
            CarDetailsController controller = loader.getController();
            controller.setApiService(apiService); // Inject API service
            // Send the selected car's details to the CarDetailsController
            controller.setCar(car); // Pass car details

            Stage stage = new Stage();
            stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            stage.setTitle("Car Details");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
