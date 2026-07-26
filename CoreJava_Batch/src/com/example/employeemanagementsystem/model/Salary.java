package com.example.employeemanagementsystem.model;

import com.example.employeemanagementsystem.util.ValidationUtil;

/**
 * Salary model class - Demonstrates Encapsulation
 * Represents salary details of an employee
 */
public class Salary {

    // Private fields - Encapsulation
    private double baseSalary;
    private double houseRentAllowance;
    private double medicalAllowance;
    private double deArness;
    private double incomeTax;
    private double providentFund;
    private double grossSalary;
    private double netSalary;

    // Constructor
    public Salary(double baseSalary) {
        setBaseSalary(baseSalary);
        calculateAllowances();
        calculateDeductions();
        calculateGrossSalary();
        calculateNetSalary();
    }

    // Getters and Setters

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        ValidationUtil.validatePositive(baseSalary, "Base Salary");
        ValidationUtil.validateSalary(baseSalary);
        this.baseSalary = baseSalary;
    }

    public double getHouseRentAllowance() {
        return houseRentAllowance;
    }

    public double getMedicalAllowance() {
        return medicalAllowance;
    }

    public double getDeArness() {
        return deArness;
    }

    public double getIncomeTax() {
        return incomeTax;
    }

    public double getProvidentFund() {
        return providentFund;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    /**
     * Calculate allowances based on base salary
     */
    private void calculateAllowances() {
        this.houseRentAllowance = baseSalary * 0.10;  // 10% HRA
        this.medicalAllowance = baseSalary * 0.05;    // 5% Medical
        this.deArness = baseSalary * 0.02;            // 2% DA
    }

    /**
     * Calculate deductions
     */
    private void calculateDeductions() {
        this.providentFund = baseSalary * 0.12;       // 12% PF
        this.incomeTax = baseSalary * 0.05;           // 5% IT
    }

    /**
     * Calculate gross salary
     */
    private void calculateGrossSalary() {
        this.grossSalary = baseSalary + houseRentAllowance +
                          medicalAllowance + deArness;
    }

    /**
     * Calculate net salary
     */
    private void calculateNetSalary() {
        this.netSalary = grossSalary - providentFund - incomeTax;
    }

    /**
     * Recalculate all values when base salary changes
     */
    public void recalculate() {
        calculateAllowances();
        calculateDeductions();
        calculateGrossSalary();
        calculateNetSalary();
    }

    @Override
    public String toString() {
        return "Salary Details:\n" +
                "  Base Salary: Rs. " + String.format("%.2f", baseSalary) + "\n" +
                "  House Rent Allowance (10%): Rs. " + String.format("%.2f", houseRentAllowance) + "\n" +
                "  Medical Allowance (5%): Rs. " + String.format("%.2f", medicalAllowance) + "\n" +
                "  Dearness Allowance (2%): Rs. " + String.format("%.2f", deArness) + "\n" +
                "  Gross Salary: Rs. " + String.format("%.2f", grossSalary) + "\n" +
                "  Provident Fund (12%): Rs. " + String.format("%.2f", providentFund) + "\n" +
                "  Income Tax (5%): Rs. " + String.format("%.2f", incomeTax) + "\n" +
                "  Net Salary: Rs. " + String.format("%.2f", netSalary);
    }
}

