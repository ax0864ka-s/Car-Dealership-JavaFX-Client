package se.lu.ics.controllers;

/**
 * Controller for managing the Finance Agreements View in the JavaFX application.
 * Handles the display of finance agreements, user interactions, and navigation to details.
 */
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import se.lu.ics.models.Customer;
import se.lu.ics.models.FinanceAgreement;
import se.lu.ics.services.ApiService;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FinanceAgreementsViewController {
    private ApiService apiService;

    @FXML
    private TableView<FinanceAgreement> tableViewFinanceAgreements;
    @FXML
    private TableColumn<FinanceAgreement, String> tableColumnFinancingNo;
    @FXML
    private TableColumn<FinanceAgreement, Double> tableColumnInterestRate;
    @FXML
    private TableColumn<FinanceAgreement, String> tableColumnLastPaymentDate;
    @FXML
    private TableColumn<FinanceAgreement, Double> tableColumnTotalPayment;

    /**
     * Handles row click events in the finance agreements table.
     * Opens the finance agreement details view on a double-click.
     */
    @FXML
    private void handleRowClick(MouseEvent event) {
        if (event.getClickCount() == 2) { // Check if the row was double-clicked
            FinanceAgreement selectedAgreement = tableViewFinanceAgreements.getSelectionModel().getSelectedItem();
            if (selectedAgreement != null) {
                openFinanceAgreementDetails(selectedAgreement);
            }
        }
    }

    /**
     * Initializes the finance agreements table by setting up column mappings.
     * Formats the last payment date for display.
     */
    public void initialize() {
        System.out.println("Initializing FinanceAgreementsViewController...");

        tableColumnFinancingNo.setCellValueFactory(new PropertyValueFactory<>("financingNo"));
        tableColumnInterestRate.setCellValueFactory(cellData -> {
            Double interestRate = cellData.getValue().getInterestRate();
            return new SimpleObjectProperty<>(interestRate != null ? interestRate : 0.0);
        });
        tableColumnTotalPayment.setCellValueFactory(cellData -> {
            Double value = cellData.getValue().getTotalPayAmount();
            return new SimpleObjectProperty<>(value != null ? value : 0.0);
        });

        tableColumnLastPaymentDate.setCellValueFactory(cellData -> {
            LocalDateTime dateTime = cellData.getValue().getLastPayDate();
            if (dateTime == null) {
                return new SimpleStringProperty("N/A");
            }
            // Convert LocalDateTime to a user-friendly date format for display
            String formattedDate = dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            return new SimpleStringProperty(formattedDate);
        });

    }

    /**
     * Sets the API service used to fetch finance agreement data.
     */
    public void setApiService(ApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Fetches the list of finance agreements from the API and populates the table view.
     * Displays an error message in the console if the API service is not initialized.
     */
    public void populateTableView() {
        if (apiService == null) {
            System.err.println("ApiService is not initialized. Cannot fetch finance agreements.");
            return;
        }

        tableViewFinanceAgreements.getItems().clear();
        try {
            List<FinanceAgreement> agreements = apiService.getFinanceAgreements();
            if (agreements == null || agreements.isEmpty()) {
                tableViewFinanceAgreements.getItems().clear(); // Clear table if no agreements exist
                return;
            }
            tableViewFinanceAgreements.getItems().addAll(agreements);
        } catch (Exception e) {
            e.printStackTrace(); // Print error details to the console in case of failure
        }
    }

    /**
     * Handles the refresh button click event.
     * Refreshes the table view by reloading finance agreement data from the API.
     */
    @FXML
    public void handleRefreshButton(ActionEvent event) {
        populateTableView();
    }

    /**
     * Handles the "Go Back" button click event.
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
            e.printStackTrace(); // Print error details to the console in case of failure
        }
    }

    /**
     * Opens the Finance Agreement Details view for the selected agreement.
     * Passes the selected finance agreement data and API service to the details controller.
     */
    private void openFinanceAgreementDetails(FinanceAgreement financeAgreement) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/FinanceAgreementDetailsView.fxml"));
            AnchorPane root = loader.load();

            // Retrieve the FinanceAgreementDetailsController instance
            FinanceAgreementDetailsController controller = loader.getController();
            controller.setApiService(apiService);
            controller.setFinanceAgreement(financeAgreement); // Send selected FA

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Finance Agreement Details");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Print error details to the console in case of failure
        }
    }
}
