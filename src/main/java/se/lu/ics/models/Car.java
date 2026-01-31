package se.lu.ics.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents a car in the system, including details such as registration
 * number,
 * make, model, price, and associated finance agreement ID.
 */
public class Car {

    private String registrationNumber;
    private String make;
    private String model;
    private int price;
    @SerializedName("financeAgreement")
    private int financeAgreementId;

    // Constructors for the Car class.
    public Car() {

    }

    public Car(String registrationNumber, String make, String model, int price, int financeAgreementId) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.price = price;
        this.financeAgreementId = financeAgreementId;
    }

    // Getters and setters for the car.

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getFinanceAgreementId() {
        return financeAgreementId;
    }

    public void setFinanceAgreementId(int financeAgreementId) {
        this.financeAgreementId = financeAgreementId;
    }
}