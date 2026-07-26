package com.example.simplecalculator.service;

import com.example.simplecalculator.model.CalculatorData;

/**
 * CalculatorService class - Contains business logic for calculator operations
 * Demonstrates:
 * - Arithmetic operators
 * - Relational operators
 * - Logical operators
 * - Conditional statements (if-else)
 * - Method overloading
 * - Scope of local variables
 */
public class CalculatorService {

    /**
     * Addition operation
     * Demonstrates: Arithmetic operator (+), scope of local variables
     */
    public static double add(double num1, double num2) {
        double sum = num1 + num2;  // Local variable with method scope
        return sum;
    }

    /**
     * Subtraction operation
     * Demonstrates: Arithmetic operator (-)
     */
    public static double subtract(double num1, double num2) {
        double difference = num1 - num2;  // Local variable
        return difference;
    }

    /**
     * Multiplication operation
     * Demonstrates: Arithmetic operator (*)
     */
    public static double multiply(double num1, double num2) {
        double product = num1 * num2;  // Local variable
        return product;
    }

    /**
     * Division operation
     * Demonstrates: Arithmetic operator (/), division by zero handling
     */
    public static double divide(double num1, double num2) {
        // Using relational operator (==) to check for zero
        if (num2 == 0) {
            System.out.println("\nERROR: Cannot divide by zero!");
            return 0;
        }
        double quotient = num1 / num2;  // Local variable
        return quotient;
    }

    /**
     * Swap numbers using pass-by-value
     * Demonstrates: Pass-by-value for primitive types
     * Changes made inside this method do NOT affect original values
     */
    public static void swapNumbers(double num1, double num2) {
        System.out.println("\n--- PASS-BY-VALUE DEMONSTRATION ---");
        System.out.println("Before Swap (Inside Method):");
        System.out.println("  num1 = " + num1);
        System.out.println("  num2 = " + num2);

        // Swap logic
        double temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("After Swap (Inside Method):");
        System.out.println("  num1 = " + num1);
        System.out.println("  num2 = " + num2);
        System.out.println("[OK] These changes are LOCAL to this method (pass-by-value)");
    }

    /**
     * Modify object data (reference copy)
     * Demonstrates: Pass-by-reference for objects
     * Changes made to the object ARE reflected outside the method
     */
    public static void modifyObjectData(CalculatorData calData) {
        System.out.println("\n--- REFERENCE COPY DEMONSTRATION ---");
        System.out.println("Before Modification (Inside Method):");
        System.out.println("  num1 = " + calData.getNum1());
        System.out.println("  num2 = " + calData.getNum2());
        System.out.println("  Memory Address (reference): " + calData.hashCode());

        // Modify object properties
        calData.setNum1(999.99);
        calData.setNum2(888.88);
        calData.setLastOperation("MODIFIED_BY_SERVICE");

        System.out.println("After Modification (Inside Method):");
        System.out.println("  num1 = " + calData.getNum1());
        System.out.println("  num2 = " + calData.getNum2());
        System.out.println("  Memory Address (same reference): " + calData.hashCode());
        System.out.println("[OK] These changes PERSIST outside the method (reference copy)");
    }

    /**
     * Type Casting Demonstration
     * Demonstrates: Implicit type casting (int to double) and explicit type casting (double to int)
     */
    public static void demonstureTypeCasting(double doubleNum) {
        System.out.println("\n--- TYPE CASTING DEMONSTRATION ---");
        System.out.println("Original double value: " + doubleNum);

        // Explicit type casting: double to int (narrowing)
        int intNum = (int) doubleNum;
        System.out.println("After explicit cast to int: " + intNum);
        System.out.println("(Note: Decimal part " + (doubleNum - intNum) + " is lost during cast)");

        // Implicit type casting: int to double (widening)
        double implicitDouble = intNum;  // Automatic promotion
        System.out.println("After implicit cast back to double: " + implicitDouble);

        // Another example with char
        int asciiValue = 65;  // ASCII value for 'A'
        char character = (char) asciiValue;  // Explicit cast
        System.out.println("ASCII " + asciiValue + " as char: '" + character + "'");
        System.out.println("[OK] Widening (int->double) is automatic; Narrowing (double->int) requires explicit cast");
    }

    /**
     * Calculate and update result in CalculatorData
     */
    public static void calculateAndStore(CalculatorData calData, String operation) {
        double result = 0;
        boolean validOperation = true;

        // Using switch statement for operation selection
        switch (operation.toLowerCase()) {
            case "add":
            case "1":
                result = add(calData.getNum1(), calData.getNum2());
                operation = "Addition";
                break;

            case "subtract":
            case "2":
                result = subtract(calData.getNum1(), calData.getNum2());
                operation = "Subtraction";
                break;

            case "multiply":
            case "3":
                result = multiply(calData.getNum1(), calData.getNum2());
                operation = "Multiplication";
                break;

            case "divide":
            case "4":
                result = divide(calData.getNum1(), calData.getNum2());
                operation = "Division";
                break;

            default:
                System.out.println("Invalid operation!");
                validOperation = false;
        }

        if (validOperation) {
            calData.setResult(result);
            calData.setLastOperation(operation);
            System.out.println("\n[OK] " + operation + " Result: " + result);
        }
    }

    /**
     * Display operation statistics
     * Demonstrates: Static variable usage
     */
    public static void displayStatistics() {
        System.out.println("\n--- STATISTICS ---");
        System.out.println("Total operations performed: " + CalculatorData.getOperationCount());
    }
}






