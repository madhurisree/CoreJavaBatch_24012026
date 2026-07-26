package com.example.employeemanagementsystem.view;

import com.example.employeemanagementsystem.model.*;
import com.example.employeemanagementsystem.service.*;
import com.example.employeemanagementsystem.repository.*;
import com.example.employeemanagementsystem.factory.EmployeeFactory;
import com.example.employeemanagementsystem.exception.*;
import com.example.employeemanagementsystem.util.IDGenerator;
import java.util.List;

/**
 * EmployeeMenuUI class - UI for employee management operations
 * Demonstrates MVC View layer
 */
public class EmployeeMenuUI {

    private InputValidator inputValidator;
    private EmployeeService employeeService;
    private EmployeeRepository employeeRepository;
    private SalaryService salaryService;

    /**
     * Constructor
     */
    public EmployeeMenuUI() {
        this.inputValidator = new InputValidator();
        this.employeeService = new EmployeeServiceImpl();
        this.employeeRepository = EmployeeRepository.getInstance();
        this.salaryService = new SalaryService();
    }

    /**
     * Display employee management menu
     */
    public void displayMenu() {
        System.out.println("\n========== EMPLOYEE MANAGEMENT ==========");
        System.out.println("1. Add New Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Delete Employee");
        System.out.println("4. View Employee Details");
        System.out.println("5. List All Employees");
        System.out.println("6. Search Employee");
        System.out.println("7. Calculate Employee Salary");
        System.out.println("8. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    /**
     * Add new employee
     */
    public void addEmployee() {
        try {
            System.out.println("\n========== ADD NEW EMPLOYEE ==========");

            String name = inputValidator.getEmployeeName();
            String email = inputValidator.getEmail();
            String phone = inputValidator.getPhone();
            double salary = inputValidator.getSalary();
            Department dept = inputValidator.getDepartment();
            Address address = inputValidator.getAddress();
            String empType = inputValidator.getEmployeeType();

            // Generate employee ID using IDGenerator utility
            String empId = IDGenerator.generateEmployeeId();

            // Create employee using factory
            Employee emp = EmployeeFactory.createEmployee(empId, name, email, phone,
                                                         salary, dept, address, empType);

            // Add to service
            employeeService.addEmployee(emp);

            inputValidator.displaySuccess("Employee added successfully!");
            System.out.println("Employee ID: " + empId);

        } catch (InvalidInputException e) {
            inputValidator.displayError(e.getMessage());
        } catch (DuplicateEmployeeException e) {
            inputValidator.displayError(e.getMessage());
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Update existing employee
     */
    public void updateEmployee() {
        try {
            System.out.println("\n========== UPDATE EMPLOYEE ==========");
            String empId = inputValidator.getStringInput("Enter Employee ID: ");

            // Get existing employee
            Employee emp = employeeService.getEmployeeById(empId);
            System.out.println("\nCurrent Details:\n" + emp.getEmployeeDetails());

            System.out.println("\n========== New Details ==========");
            String name = inputValidator.getEmployeeName();
            String email = inputValidator.getEmail();
            String phone = inputValidator.getPhone();
            double salary = inputValidator.getSalary();

            // Update employee
            emp.setName(name);
            emp.setEmail(email);
            emp.setPhone(phone);
            emp.setBaseSalary(salary);

            employeeService.updateEmployee(emp);
            inputValidator.displaySuccess("Employee updated successfully!");

        } catch (EmployeeNotFoundException e) {
            inputValidator.displayError(e.getMessage());
        } catch (InvalidInputException e) {
            inputValidator.displayError(e.getMessage());
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Delete employee
     */
    public void deleteEmployee() {
        try {
            System.out.println("\n========== DELETE EMPLOYEE ==========");
            String empId = inputValidator.getStringInput("Enter Employee ID: ");

            Employee emp = employeeService.getEmployeeById(empId);
            System.out.println("\nEmployee: " + emp.getName());

            if (inputValidator.getConfirmation("Are you sure you want to delete this employee?")) {
                employeeService.deleteEmployee(empId);
                inputValidator.displaySuccess("Employee deleted successfully!");
            } else {
                System.out.println("Delete operation cancelled.");
            }

        } catch (EmployeeNotFoundException e) {
            inputValidator.displayError(e.getMessage());
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * View employee details
     */
    public void viewEmployeeDetails() {
        try {
            System.out.println("\n========== VIEW EMPLOYEE DETAILS ==========");
            String empId = inputValidator.getStringInput("Enter Employee ID: ");

            Employee emp = employeeService.getEmployeeById(empId);
            System.out.println("\n" + emp.getEmployeeDetails());
            System.out.println("\nCalculated Salary: Rs. " +
                String.format("%.2f", salaryService.calculateSalary(emp)));

        } catch (EmployeeNotFoundException e) {
            inputValidator.displayError(e.getMessage());
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * List all employees
     */
    public void listAllEmployees() {
        try {
            System.out.println("\n========== ALL EMPLOYEES ==========");
            List<Employee> employees = employeeService.getAllEmployees();

            if (employees.isEmpty()) {
                System.out.println("No employees in the system.");
                return;
            }

            System.out.println(String.format("%-10s %-20s %-20s %-15s",
                             "Employee ID", "Name", "Email", "Type"));
            System.out.println("=============================================================");

            for (Employee emp : employees) {
                System.out.println(String.format("%-10s %-20s %-20s %-15s",
                                 emp.getEmpId(), emp.getName(), emp.getEmail(),
                                 emp.getEmployeeType()));
            }

            System.out.println("\nTotal Employees: " + employees.size());

        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Search employee
     */
    public void searchEmployee() {
        System.out.println("\n========== SEARCH EMPLOYEE ==========");
        System.out.println("1. Search by Name");
        System.out.println("2. Search by Email");
        System.out.println("3. Search by Department");
        int choice = inputValidator.getIntInput("Select search option (1-3): ");

        try {
            switch (choice) {
                case 1:
                    searchByName();
                    break;
                case 2:
                    searchByEmail();
                    break;
                case 3:
                    searchByDepartment();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Search employee by name
     */
    private void searchByName() {
        String name = inputValidator.getStringInput("Enter Name to search: ");
        List<Employee> results = employeeService.searchByName(name);
        displaySearchResults(results);
    }

    /**
     * Search employee by email
     */
    private void searchByEmail() {
        String email = inputValidator.getStringInput("Enter Email to search: ");
        List<Employee> results = employeeService.searchByEmail(email);
        displaySearchResults(results);
    }

    /**
     * Search employee by department
     */
    private void searchByDepartment() {
        String dept = inputValidator.getStringInput("Enter Department to search: ");
        List<Employee> results = employeeService.searchByDepartment(dept);
        displaySearchResults(results);
    }

    /**
     * Display search results
     */
    private void displaySearchResults(List<Employee> results) {
        if (results.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println(String.format("\n%-10s %-20s %-20s %-15s",
                         "Employee ID", "Name", "Email", "Type"));
        System.out.println("=============================================================");

        for (Employee emp : results) {
            System.out.println(String.format("%-10s %-20s %-20s %-15s",
                             emp.getEmpId(), emp.getName(), emp.getEmail(),
                             emp.getEmployeeType()));
        }

        System.out.println("\nTotal Results: " + results.size());
    }

    /**
     * Calculate employee salary
     */
    public void calculateSalary() {
        try {
            System.out.println("\n========== CALCULATE SALARY ==========");
            String empId = inputValidator.getStringInput("Enter Employee ID: ");

            Employee emp = employeeService.getEmployeeById(empId);
            double salary = salaryService.calculateSalary(emp);

            System.out.println("\nEmployee: " + emp.getName());
            System.out.println("Employee Type: " + emp.getEmployeeTypeDescription());
            System.out.println("Base Salary: Rs. " + emp.getBaseSalary());
            System.out.println("Calculated Salary: Rs. " + String.format("%.2f", salary));

        } catch (EmployeeNotFoundException e) {
            inputValidator.displayError(e.getMessage());
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }
}

