package se.lu.ics.services;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import com.google.gson.Gson;
import se.lu.ics.models.Car;
import se.lu.ics.models.Customer;
import se.lu.ics.models.FinanceAgreement;
import com.google.gson.GsonBuilder;
import java.time.LocalDateTime;
import se.lu.ics.utils.LocalDateTimeAdapter;

/**
 * Service class responsible for making API requests and handling data conversion.
 * Uses apiclient for HTTP communication and Gson for JSON parsing.
 */
public class ApiService {
    private final ApiClient apiClient;
    private final Gson gson;

    /**
     * Constructs an ApiService with a specified base URL.
     * Initializes the ApiClient and configures Gson for JSON parsing..
     */
    public ApiService(String baseUrl) {
        this.apiClient = new ApiClient(baseUrl);
        this.gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter()) // Use LocalDateTime!
            .create();
    }

    //Fetches a list of all cars from the API.
    public List<Car> getCars() throws IOException, InterruptedException {
        String response = apiClient.get("/api/cars");
        Car[] carsArray = gson.fromJson(response, Car[].class);
        return Arrays.asList(carsArray);
    }
    
    //Fetches a list of all customers from the API.
    public List<Customer> getCustomers() throws IOException, InterruptedException {
        String response = apiClient.get("/api/customers");
        Customer[] customersArray = gson.fromJson(response, Customer[].class);
        return Arrays.asList(customersArray);
    }

    //Fetches a list of all finance agreements from the API.
    public List<FinanceAgreement> getFinanceAgreements() throws IOException, InterruptedException {
        String response = apiClient.get("/api/financeAgreements");
        FinanceAgreement[] financeAgreementsArray = gson.fromJson(response, FinanceAgreement[].class);
        return Arrays.asList(financeAgreementsArray);
    }

    //Fetches a specific customer from the API using the customer's ID.
    public Customer getCustomerById(int id) throws IOException, InterruptedException {
        String response = apiClient.get("/api/customers/" + id);
        return gson.fromJson(response, Customer.class);
    }

    //Fetches a specific finance agreement from the API using the agreement ID.
    public FinanceAgreement getFinanceAgreementById(int id) throws IOException, InterruptedException {
        String response = apiClient.get("/api/financeAgreements/" + id);
        return gson.fromJson(response, FinanceAgreement.class);
    }

    // Fetches all finance agreements associated with a specific customer.
    public List<FinanceAgreement> getFinanceAgreementsByCustomer(int customerId) throws IOException, InterruptedException {
        String response = apiClient.get("/api/customers/" + customerId + "/financeAgreements");
        FinanceAgreement[] financeAgreementsArray = gson.fromJson(response, FinanceAgreement[].class);
        return Arrays.asList(financeAgreementsArray);
    }
}