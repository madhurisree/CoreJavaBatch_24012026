package com.example.employeemanagementsystem.model;

/**
 * ContractorEmployee class - Demonstrates Inheritance and Polymorphism
 * Represents a contractor employee with contract duration
 */
public class ContractorEmployee extends Employee {

    // Additional fields for contractor employees
    private double contractValue;
    private int contractDurationMonths;
    private String contractEndDate;

    // Constructor
    public ContractorEmployee(String empId, String name, String email, String phone,
                             double baseSalary, Department department, Address address) {
        super(empId, name, email, phone, baseSalary, department, address, "CONTRACTOR");
        this.contractValue = baseSalary;
        this.contractDurationMonths = 12;
        this.contractEndDate = "";
    }

    // Getters and Setters

    public double getContractValue() {
        return contractValue;
    }

    public void setContractValue(double contractValue) {
        if (contractValue <= 0) {
            throw new IllegalArgumentException("Contract value must be positive");
        }
        this.contractValue = contractValue;
    }

    public int getContractDurationMonths() {
        return contractDurationMonths;
    }

    public void setContractDurationMonths(int contractDurationMonths) {
        if (contractDurationMonths <= 0) {
            throw new IllegalArgumentException("Contract duration must be positive");
        }
        this.contractDurationMonths = contractDurationMonths;
    }

    public String getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(String contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    /**
     * Calculate salary for contractor employee
     * Monthly salary = contract value / contract duration months
     * Demonstrates Polymorphism (method overriding)
     * @return calculated monthly salary
     */
    @Override
    public double calculateSalary() {
        double monthlySalary = contractValue / contractDurationMonths;

        // Contractors get no benefits, but add 3% service charge
        double serviceCharge = monthlySalary * 0.03;

        return monthlySalary + serviceCharge;
    }

    /**
     * Get employee type description
     * @return description
     */
    @Override
    public String getEmployeeTypeDescription() {
        return "Contractor Employee (Contract-based)";
    }

    /**
     * Check if contract is still active
     * @return true if active, false otherwise
     */
    public boolean isContractActive() {
        // This is a simplified check
        // In real scenario, compare dates
        return true;
    }

    /**
     * Renew contract
     * @param newContractValue New contract value
     * @param durationMonths New duration in months
     */
    public void renewContract(double newContractValue, int durationMonths) {
        setContractValue(newContractValue);
        setContractDurationMonths(durationMonths);
    }

    @Override
    public String toString() {
        return "ContractorEmployee{" +
                "empId='" + getEmpId() + '\'' +
                ", name='" + getName() + '\'' +
                ", contractValue=" + contractValue +
                ", contractDurationMonths=" + contractDurationMonths +
                '}';
    }
}

