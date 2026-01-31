package se.lu.ics.models;

import java.util.List;
import com.google.gson.annotations.SerializedName;

/**
 * Represents a customer in the system, containing personal details such as 
 * customer number, age, name, phone number, salary, debt, and finance agreements.
 */
public class Customer {

    @SerializedName("number")
    private String CustNo;

    @SerializedName("age")
    private int CustAge;

    @SerializedName("name")
    private String CustName;

    @SerializedName("phoneNumber")
    private String CustPhoneNo;

    @SerializedName("salary")
    private double CustSalary;

    @SerializedName("debt") 
    private double CustDebt;

    @SerializedName("financeAgreements")
    private List<FinanceAgreement> financeAgreements;

    public Customer() {
    }

    public Customer(String CustNo, int CustAge, String CustName, String CustPhoneNo, double CustSalary,
            double CustDebt) {
        this.CustNo = CustNo;
        this.CustAge = CustAge;
        this.CustName = CustName;
        this.CustPhoneNo = CustPhoneNo;
        this.CustSalary = CustSalary;
        this.CustDebt = CustDebt;
    }

    /**
     * Getters and setters for customer.
     */
    public String getCustNo() {
        return CustNo;
    }

    public void setCustNo(String custNo) {
        CustNo = custNo;
    }

    public int getCustAge() {
        return CustAge;
    }

    public void setCustAge(int custAge) {
        CustAge = custAge;
    }

    public String getCustName() {
        return CustName;
    }

    public void setCustName(String custName) {
        CustName = custName;
    }

    public String getCustPhoneNo() {
        return CustPhoneNo;
    }

    public void setCustPhoneNo(String custPhoneNo) {
        CustPhoneNo = custPhoneNo;
    }

    public double getCustSalary() {
        return CustSalary;
    }

    public void setCustSalary(double custSalary) {
        CustSalary = custSalary;
    }

    public double getCustDebt() { 
        return CustDebt;
    }

    public void setCustDebt(double custDebt) { 
        CustDebt = custDebt;
    }

    public List<FinanceAgreement> getFinanceAgreements() {
        return financeAgreements;
    }

    public void setFinanceAgreements(List<FinanceAgreement> financeAgreements) {
        this.financeAgreements = financeAgreements;
    }
}
