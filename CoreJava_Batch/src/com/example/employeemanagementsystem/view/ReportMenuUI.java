package com.example.employeemanagementsystem.view;

import com.example.employeemanagementsystem.service.ReportService;
import com.example.employeemanagementsystem.repository.DepartmentRepository;
import com.example.employeemanagementsystem.model.Department;
import com.example.employeemanagementsystem.exception.DepartmentException;
import java.util.List;

/**
 * ReportMenuUI class - UI for report generation
 * Demonstrates MVC View layer for reports
 */
public class ReportMenuUI {

    private InputValidator inputValidator;
    private ReportService reportService;
    private DepartmentRepository departmentRepository;

    /**
     * Constructor
     */
    public ReportMenuUI() {
        this.inputValidator = new InputValidator();
        this.reportService = new ReportService();
        this.departmentRepository = DepartmentRepository.getInstance();
    }

    /**
     * Display reports menu
     */
    public void displayMenu() {
        System.out.println("\n========== REPORTS ==========");
        System.out.println("1. Payroll Report (All Employees)");
        System.out.println("2. Department-wise Report");
        System.out.println("3. Employee Detail Report");
        System.out.println("4. System Summary Report");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    /**
     * Generate payroll report
     */
    public void generatePayrollReport() {
        try {
            System.out.println("\n========== GENERATING PAYROLL REPORT ==========");
            String report = reportService.generatePayrollReport();
            System.out.println(report);
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Generate department-wise report
     */
    public void generateDepartmentReport() {
        try {
            System.out.println("\n========== DEPARTMENT-WISE REPORT ==========");

            // Display available departments
            List<Department> departments = departmentRepository.getAllDepartments();
            System.out.println("\nAvailable Departments:");
            for (int i = 0; i < departments.size(); i++) {
                Department dept = departments.get(i);
                System.out.println((i + 1) + ". " + dept.getDeptName());
            }

            int choice = inputValidator.getIntInput("Select Department (1-" + departments.size() + "): ");

            if (choice < 1 || choice > departments.size()) {
                inputValidator.displayError("Invalid selection.");
                return;
            }

            String deptName = departments.get(choice - 1).getDeptName();
            String report = reportService.generateDepartmentReport(deptName);
            System.out.println(report);

        } catch (DepartmentException e) {
            inputValidator.displayError(e.getMessage());
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Generate employee detail report
     */
    public void generateEmployeeDetailReport() {
        try {
            System.out.println("\n========== EMPLOYEE DETAIL REPORT ==========");
            String empId = inputValidator.getStringInput("Enter Employee ID: ");

            String report = reportService.generateEmployeeDetailReport(empId);
            System.out.println(report);

        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }

    /**
     * Generate summary report
     */
    public void generateSummaryReport() {
        try {
            System.out.println("\n========== GENERATING SUMMARY REPORT ==========");
            String report = reportService.generateSummaryReport();
            System.out.println(report);
        } catch (Exception e) {
            inputValidator.displayError(e.getMessage());
        }
    }
}

