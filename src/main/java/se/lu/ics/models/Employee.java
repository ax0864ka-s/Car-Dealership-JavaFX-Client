package se.lu.ics.models;

import java.util.List;

/**
 * Represents an employee in the system, including details such as name, 
 * employee number, title, and associated handling records.
 */
public class Employee {

    private String empName;
    private String empNo; 
    private String empTitle;
    private List<HandlingRecord> handlingRecords;

    public Employee() {
    }

    public Employee(String empName, String empNo, String empTitle) {
        this.empName = empName;
        this.empNo = empNo;
        this.empTitle = empTitle;
    }

    /**
     * Getters and setters for employee.
     */
    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getEmpTitle() {
        return empTitle;
    }

    public void setEmpTitle(String empTitle) {
        this.empTitle = empTitle;
    }

    public List<HandlingRecord> getHandlingRecords() {
        return handlingRecords;
    }

    public void setHandlingRecords(List<HandlingRecord> handlingRecords) {
        this.handlingRecords = handlingRecords;
    }

}
