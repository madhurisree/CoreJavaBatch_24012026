package com.example.employeemanagementsystem.model;

/**
 * FullTimeEmployee class - Demonstrates Inheritance and Polymorphism
 * Represents a full-time employee with salary benefits
 */
public class FullTimeEmployee extends Employee {

    // Additional field for full-time employees
    private double annualBonus;

    // Constructor
    public FullTimeEmployee(String empId, String name, String email, String phone,
                           double baseSalary, Department department, Address address) {
        super(empId, name, email, phone, baseSalary, department, address, "FULLTIME");
        this.annualBonus = 0.0;
    }

    // Getters and Setters

    public double getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(double annualBonus) {
        if (annualBonus < 0) {
            throw new IllegalArgumentException("Annual bonus cannot be negative");
        }
        this.annualBonus = annualBonus;
    }

    /**
     * Calculate salary for full-time employee
     * Includes base salary + 10% HRA + 5% Medical + Benefits
     * Demonstrates Polymorphism (method overriding)
     * @return calculated salary
     */
    @Override
    public double calculateSalary() {
        double hra = getBaseSalary() * 0.10;
        double medical = getBaseSalary() * 0.05;
        double bonus = getBaseSalary() * 0.10;  // 10% annual bonus

        return getBaseSalary() + hra + medical + bonus;
    }

    /**
     * Get employee type description
     * @return description
     */
    @Override
    public String getEmployeeTypeDescription() {
        return "Full-Time Employee (Permanent)";
    }

    /**
     * Apply annual bonus specific to full-time employees
     * @param bonusPercentage Bonus percentage
     * @return bonus amount
     */
    @Override
    public double applyBonus(double bonusPercentage) {
        double bonus = (getBaseSalary() * bonusPercentage) / 100;
        this.annualBonus += bonus;
        return bonus;
    }

    @Override
    public String toString() {
        return "FullTimeEmployee{" +
                "empId='" + getEmpId() + '\'' +
                ", name='" + getName() + '\'' +
                ", baseSalary=" + getBaseSalary() +
                ", annualBonus=" + annualBonus +
                '}';
    }
}

