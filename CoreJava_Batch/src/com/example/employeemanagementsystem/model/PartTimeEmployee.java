package com.example.employeemanagementsystem.model;

/**
 * PartTimeEmployee class - Demonstrates Inheritance and Polymorphism
 * Represents a part-time employee with hourly wages
 */
public class PartTimeEmployee extends Employee {

    // Additional fields for part-time employees
    private double hourlyRate;
    private int hoursPerWeek;

    // Constructor
    public PartTimeEmployee(String empId, String name, String email, String phone,
                           double baseSalary, Department department, Address address) {
        super(empId, name, email, phone, baseSalary, department, address, "PARTTIME");
        this.hourlyRate = baseSalary;  // For part-time, base salary is hourly rate
        this.hoursPerWeek = 20;        // Default 20 hours per week
    }

    // Getters and Setters

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly rate must be positive");
        }
        this.hourlyRate = hourlyRate;
        this.setBaseSalary(hourlyRate);  // Update base salary
    }

    public int getHoursPerWeek() {
        return hoursPerWeek;
    }

    public void setHoursPerWeek(int hoursPerWeek) {
        if (hoursPerWeek <= 0 || hoursPerWeek > 40) {
            throw new IllegalArgumentException("Hours per week must be between 1 and 40");
        }
        this.hoursPerWeek = hoursPerWeek;
    }

    /**
     * Calculate salary for part-time employee
     * Based on hourly rate and hours per week * 4 weeks
     * Demonstrates Polymorphism (method overriding)
     * @return calculated salary
     */
    @Override
    public double calculateSalary() {
        // Monthly salary = hourly rate * hours per week * 4 weeks
        double monthlySalary = hourlyRate * hoursPerWeek * 4;

        // Add 5% medical allowance
        double medical = monthlySalary * 0.05;

        // Add 5% part-time bonus
        double bonus = monthlySalary * 0.05;

        return monthlySalary + medical + bonus;
    }

    /**
     * Get employee type description
     * @return description
     */
    @Override
    public String getEmployeeTypeDescription() {
        return "Part-Time Employee (Hourly)";
    }

    /**
     * Get weekly salary
     * @return weekly salary
     */
    public double getWeeklySalary() {
        return hourlyRate * hoursPerWeek;
    }

    @Override
    public String toString() {
        return "PartTimeEmployee{" +
                "empId='" + getEmpId() + '\'' +
                ", name='" + getName() + '\'' +
                ", hourlyRate=" + hourlyRate +
                ", hoursPerWeek=" + hoursPerWeek +
                '}';
    }
}

