package com.example.simplecalculator.main;

import com.example.simplecalculator.model.CalculatorData;
import com.example.simplecalculator.service.CalculatorService;
import com.example.simplecalculator.util.InputUtil;
import com.example.simplecalculator.util.ValidationUtil;

/**
 * CalculatorApp - Main application entry point
 * Demonstrates:
 * - Variables and data types (int, float, double, char, boolean, String)
 * - Operators (arithmetic, relational, logical)
 * - Type casting (implicit and explicit)
 * - Scope of variables (local, instance, static)
 * - Pass by value (primitive example)
 * - Reference copy vs value copy (object example)
 * - Scanner for user input
 * - Conditional statements (if, switch)
 * - Loops (do-while menu system)
 */
public class CalculatorApp {
    // Static variable - shared across all method calls
    private static int appLaunchCount = 0;

    public static void main(String[] args) {
        appLaunchCount++;

        System.out.println("======================================================");
        System.out.println("   SIMPLE CALCULATOR SYSTEM - CORE JAVA PROJECT");
        System.out.println("     (Demonstrating All Core Java Concepts)");
        System.out.println("======================================================");

        // Get initial numbers from user
        System.out.println("\n[INFO] Please enter two numbers for calculator operations:");
        double num1 = InputUtil.getDoubleInput("  Enter Number 1: ");
        double num2 = InputUtil.getDoubleInput("  Enter Number 2: ");

        // Validate input
        if (!ValidationUtil.areBothValid(num1, num2)) {
            System.out.println("[ERROR] Invalid numbers! Exiting...");
            return;
        }

        // Create CalculatorData object (reference type)
        CalculatorData calculatorData = new CalculatorData(num1, num2);
        System.out.println("\n[OK] Calculator initialized with your numbers.");

        // Menu-driven do-while loop
        boolean continueApp = true;
        do {
            displayMenu();
            int choice = InputUtil.getIntInput("\n>> Enter your choice (1-8): ");

            // Using switch statement for menu selection
            switch (choice) {
                case 1:
                    // Addition
                    performAddition(calculatorData);
                    break;

                case 2:
                    // Subtraction
                    performSubtraction(calculatorData);
                    break;

                case 3:
                    // Multiplication
                    performMultiplication(calculatorData);
                    break;

                case 4:
                    // Division
                    performDivision(calculatorData);
                    break;

                case 5:
                    // Swap numbers (Pass-by-value demo)
                    performSwap(calculatorData);
                    break;

                case 6:
                    // Modify object data (Reference copy demo)
                    performModifyObject(calculatorData);
                    break;

                case 7:
                    // Type casting demo
                    performTypeCastingDemo(calculatorData);
                    break;

                case 8:
                    // Exit
                    continueApp = false;
                    System.out.println("\n[INFO] Thank you for using Simple Calculator! Goodbye!");
                    break;

                default:
                    System.out.println("[ERROR] Invalid choice! Please select a valid option (1-8).");
            }

            // Show current data
            if (continueApp && choice >= 1 && choice <= 4) {
                calculatorData.displayData();
            }

        } while (continueApp);  // Demonstrating do-while loop

        // Display final statistics
        CalculatorService.displayStatistics();
        System.out.println("App launch count (static variable): " + appLaunchCount);

        // Close scanner properly
        InputUtil.closeScanner();
    }

    /**
     * Display menu
     * Demonstrates: String type and conditionals
     */
    private static void displayMenu() {
        System.out.println("\n======================================================");
        System.out.println("                    CALCULATOR MENU");
        System.out.println("======================================================");
        System.out.println("  1. Addition");
        System.out.println("  2. Subtraction");
        System.out.println("  3. Multiplication");
        System.out.println("  4. Division");
        System.out.println("  5. Swap Numbers (Pass-by-Value Demo)");
        System.out.println("  6. Modify Object Data (Reference Copy Demo)");
        System.out.println("  7. Type Casting Demo");
        System.out.println("  8. Exit");
        System.out.println("======================================================");
    }

    /**
     * Perform addition operation
     * Demonstrates: Method organization, separation of concerns
     */
    private static void performAddition(CalculatorData calData) {
        System.out.println("\n[OPERATION] ADDITION");
        CalculatorService.calculateAndStore(calData, "add");
    }

    /**
     * Perform subtraction operation
     */
    private static void performSubtraction(CalculatorData calData) {
        System.out.println("\n[OPERATION] SUBTRACTION");
        CalculatorService.calculateAndStore(calData, "subtract");
    }

    /**
     * Perform multiplication operation
     */
    private static void performMultiplication(CalculatorData calData) {
        System.out.println("\n[OPERATION] MULTIPLICATION");
        CalculatorService.calculateAndStore(calData, "multiply");
    }

    /**
     * Perform division operation
     */
    private static void performDivision(CalculatorData calData) {
        System.out.println("\n[OPERATION] DIVISION");
        CalculatorService.calculateAndStore(calData, "divide");
    }

    /**
     * Demonstrate pass-by-value
     * Demonstrates: Primitive type pass-by-value
     */
    private static void performSwap(CalculatorData calData) {
        System.out.println("\n\n======================================================");
        System.out.println("UNDERSTANDING PASS-BY-VALUE (Primitive Types)");
        System.out.println("======================================================");

        double originalNum1 = calData.getNum1();
        double originalNum2 = calData.getNum2();

        // Pass primitives to method - changes don't affect original values
        CalculatorService.swapNumbers(calData.getNum1(), calData.getNum2());

        System.out.println("\nAfter method call (Back in main method):");
        System.out.println("  num1 = " + calData.getNum1() + " (unchanged from " + originalNum1 + ")");
        System.out.println("  num2 = " + calData.getNum2() + " (unchanged from " + originalNum2 + ")");
        System.out.println("\n[KEY CONCEPT] Primitives are passed by VALUE");
        System.out.println("   Any modifications inside the method don't affect the original values!");
    }

    /**
     * Demonstrate reference copy (object modification)
     * Demonstrates: Reference type pass-by-reference
     */
    private static void performModifyObject(CalculatorData calData) {
        System.out.println("\n\n======================================================");
        System.out.println("UNDERSTANDING REFERENCE COPY (Object Types)");
        System.out.println("======================================================");

        double originalNum1 = calData.getNum1();
        double originalNum2 = calData.getNum2();
        System.out.println("Before method call (In main method):");
        System.out.println("  num1 = " + originalNum1);
        System.out.println("  num2 = " + originalNum2);
        System.out.println("  Memory Address (reference): " + calData.hashCode());

        // Pass object reference - changes DO affect the object
        CalculatorService.modifyObjectData(calData);

        System.out.println("\nAfter method call (Back in main method):");
        System.out.println("  num1 = " + calData.getNum1() + " (CHANGED from " + originalNum1 + ")");
        System.out.println("  num2 = " + calData.getNum2() + " (CHANGED from " + originalNum2 + ")");
        System.out.println("  Memory Address (same reference): " + calData.hashCode());
        System.out.println("\n[KEY CONCEPT] Objects are passed by REFERENCE");
        System.out.println("   Modifications inside the method affect the original object!");
    }

    /**
     * Demonstrate type casting
     * Demonstrates: Explicit type casting (double to int), implicit type casting
     */
    private static void performTypeCastingDemo(CalculatorData calData) {
        System.out.println("\n\n======================================================");
        System.out.println("TYPE CASTING DEMONSTRATION (Implicit & Explicit)");
        System.out.println("======================================================");

        // Use the result value for type casting demo
        CalculatorService.demonstureTypeCasting(calData.getResult());

        // Additional example with division result
        System.out.println("\n--- Additional Example with Current Numbers ---");
        double divisionResult = CalculatorService.divide(calData.getNum1(), calData.getNum2());
        System.out.println("Division Result (double): " + divisionResult);

        // Explicit cast to int
        int intResult = (int) divisionResult;
        System.out.println("After explicit cast to int: " + intResult);

        // Implicit cast int to long
        long longResult = intResult;  // Widening - automatic
        System.out.println("After implicit cast to long: " + longResult);
    }
}











