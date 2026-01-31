package se.lu.ics.models;

import com.google.gson.annotations.SerializedName;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/*represents a finance agreement with attributes such as financing number, interest rate, 
last payment date, monthly payment amount, total payment amount, list of cars, list of payments, 
list of handling records, and customer id.
*/
public class FinanceAgreement {

    @SerializedName("number")
    private String financingNo;

    @SerializedName("interestRate")
    private Double interestRate;

    @SerializedName("lastPaymentDate")
    private LocalDateTime lastPayDate;

    @SerializedName("monthlyPaymentAmount")
    private Double monthlyPayAmount;

    @SerializedName("totalPaymentAmount")
    private Double totalPayAmount;

    @SerializedName("cars")
    private List<Car> cars = new ArrayList<>();

    @SerializedName("payments")
    private List<Payment> payments = new ArrayList<>();

    @SerializedName("handlingRecords")
    private List<HandlingRecord> handlingRecords = new ArrayList<>();

    @SerializedName("customer")
    private int customerId;

    public FinanceAgreement() {
    }

    public FinanceAgreement(String financingNo, Double interestRate, LocalDateTime lastPayDate,
            Double monthlyPayAmount, Double totalPayAmount) {
        this.financingNo = financingNo;
        this.interestRate = interestRate;
        this.lastPayDate = lastPayDate;
        this.monthlyPayAmount = monthlyPayAmount;
        this.totalPayAmount = totalPayAmount;
    }

    //getter and setter for FA. 

    public String getFinancingNo() {
        return financingNo;
    }

    public void setFinancingNo(String financingNo) {
        this.financingNo = financingNo;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public LocalDateTime getLastPayDate() {
        return lastPayDate;
    }

    public void setLastPayDate(LocalDateTime lastPayDate) {
        this.lastPayDate = lastPayDate;
    }

    public Double getMonthlyPayAmount() {
        return monthlyPayAmount;
    }

    public void setMonthlyPayAmount(Double monthlyPayAmount) {
        this.monthlyPayAmount = monthlyPayAmount;
    }

    public Double getTotalPayAmount() {
        return totalPayAmount;
    }

    public void setTotalPayAmount(Double totalPayAmount) {
        this.totalPayAmount = totalPayAmount;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public List<HandlingRecord> getHandlingRecords() {
        return handlingRecords;
    }

    public void setHandlingRecords(List<HandlingRecord> handlingRecords) {
        this.handlingRecords = handlingRecords;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
