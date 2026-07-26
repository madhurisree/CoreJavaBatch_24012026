package com.example.employeemanagementsystem.view;

import com.example.employeemanagementsystem.model.*;
import com.example.employeemanagementsystem.service.*;
import com.example.employeemanagementsystem.repository.*;
import com.example.employeemanagementsystem.factory.EmployeeFactory;
import com.example.employeemanagementsystem.exception.*;
import com.example.employeemanagementsystem.util.ValidationUtil;
import java.util.Scanner;
import java.util.List;

/**
 * InputValidator class - Validates and collects user input
 * Demonstrates separation of concerns in UI layer
 */
public class InputValidator {

    private Scanner scanner;

    /**
     * Constructor
     */
    public InputValidator() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Get valid string input
     * @param prompt Display prompt
     * @return Valid string
     */
    public String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Get valid integer input
     * @param prompt Display prompt
     * @return Valid integer
     */
    public int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid integer.");
            }
        }
    }

    /**
     * Get valid double input
     * @param prompt Display prompt
     * @return Valid double
     */
    public double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid number.");
            }
        }
    }

    /**
     * Get valid employee name
     * @return Valid employee name
     */
    public String getEmployeeName() {
        while (true) {
            try {
                String name = getStringInput("Enter Employee Name (3-50 characters): ");
                ValidationUtil.validateName(name);
                return name;
            } catch (InvalidInputException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    /**
     * Get valid email
     * @return Valid email
     */
    public String getEmail() {
        while (true) {
            try {
                String email = getStringInput("Enter Email: ");
                ValidationUtil.validateEmail(email);
                return email;
            } catch (InvalidInputException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    /**
     * Get valid phone number
     * @return Valid phone number
     */
    public String getPhone() {
        while (true) {
            try {
                String phone = getStringInput("Enter Phone (10 digits): ");
                ValidationUtil.validatePhone(phone);
                return phone;
            } catch (InvalidInputException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    /**
     * Get valid salary
     * @return Valid salary
     */
    public double getSalary() {
        while (true) {
            try {
                double salary = getDoubleInput("Enter Base Salary: Rs. ");
                ValidationUtil.validateSalary(salary);
                return salary;
            } catch (InvalidInputException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    /**
     * Get valid department
     * @return Valid department
     */
    public Department getDepartment() {
        DepartmentRepository deptRepo = DepartmentRepository.getInstance();
        List<Department> departments = deptRepo.getAllDepartments();

        System.out.println("\n========== Available Departments ==========");
        for (int i = 0; i < departments.size(); i++) {
            Department dept = departments.get(i);
            System.out.println((i + 1) + ". " + dept.getDeptName() + " (" + dept.getDeptCode() + ")");
        }

        while (true) {
            try {
                int choice = getIntInput("Select Department (1-" + departments.size() + "): ");
                if (choice < 1 || choice > departments.size()) {
                    System.out.println("ERROR: Invalid selection.");
                    continue;
                }
                return departments.get(choice - 1);
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    /**
     * Get valid address
     * @return Valid address
     */
    public Address getAddress() {
        System.out.println("\n========== Enter Address Details ==========");
        String street = getStringInput("Enter Street: ");
        String city = getStringInput("Enter City: ");
        String postal = getStringInput("Enter Postal Code: ");
        String country = getStringInput("Enter Country: ");

        return new Address(street, city, postal, country);
    }

    /**
     * Get valid employee type
     * @return Valid employee type
     */
    public String getEmployeeType() {
        System.out.println("\n========== Select Employee Type ==========");
        System.out.println("1. Full-Time (Permanent)");
        System.out.println("2. Part-Time (Hourly)");
        System.out.println("3. Contractor (Contract-based)");

        while (true) {
            int choice = getIntInput("Select Type (1-3): ");
            switch (choice) {
                case 1: return "FULLTIME";
                case 2: return "PARTTIME";
                case 3: return "CONTRACTOR";
                default:
                    System.out.println("ERROR: Invalid selection. Please try again.");
            }
        }
    }

    /**
     * Get confirmation from user
     * @param message Confirmation message
     * @return true if yes, false if no
     */
    public boolean getConfirmation(String message) {
        System.out.print(message + " (Y/N): ");
        String response = scanner.nextLine().trim().toUpperCase();
        return response.equals("Y") || response.equals("YES");
    }

    /**
     * Display message
     * @param message Message to display
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Display error message
     * @param message Error message
     */
    public void displayError(String message) {
        System.out.println("ERROR: " + message);
    }

    /**
     * Display success message
     * @param message Success message
     */
    public void displaySuccess(String message) {
        System.out.println("SUCCESS: " + message);
    }

    /**
     * Close scanner
     */
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}

