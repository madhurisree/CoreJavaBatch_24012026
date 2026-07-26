package com.example.simplecalculator.model;

/**
 * CalculatorData class - Represents data for calculator operations
 * Demonstrates:
 * - Instance variables (non-static)
 * - Reference type (objects)
 * - Object state management
 */
public class CalculatorData {
    // Instance variables
    private double num1;
    private double num2;
    private double result;
    private String lastOperation;
    private static int operationCount = 0;  // Static variable - shared across all instances

    // Constructor
    public CalculatorData(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
        this.result = 0;
        this.lastOperation = "NONE";
    }

    // Getters
    public double getNum1() {
        return num1;
    }

    public double getNum2() {
        return num2;
    }

    public double getResult() {
        return result;
    }

    public String getLastOperation() {
        return lastOperation;
    }

    public static int getOperationCount() {
        return operationCount;
    }

    // Setters
    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public void setLastOperation(String operation) {
        this.lastOperation = operation;
        operationCount++;  // Increment static variable
    }

    // Display data
    public void displayData() {
        System.out.println("\n--- Calculator Data ---");
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
        System.out.println("Result: " + result);
        System.out.println("Last Operation: " + lastOperation);
    }
}

