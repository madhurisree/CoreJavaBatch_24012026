package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.model.Employee;
import com.example.employeemanagementsystem.repository.EmployeeRepository;
import java.util.List;

/**
 * ReportService class - Generates various reports
 * Demonstrates business logic for report generation
 */
public class ReportService {

    private EmployeeRepository employeeRepository;
    private SalaryService salaryService;

    /**
     * Constructor
     */
    public ReportService() {
        this.employeeRepository = EmployeeRepository.getInstance();
        this.salaryService = new SalaryService();
    }

    /**
     * Generate payroll report for all employees
     * @return Payroll report as string
     */
    public String generatePayrollReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n========== PAYROLL REPORT ==========\n");
        report.append("Generated on: ").append(java.time.LocalDate.now()).append("\n\n");

        List<Employee> employees = employeeRepository.getAllEmployees();

        if (employees.isEmpty()) {
            report.append("No employees in the system.\n");
            return report.toString();
        }

        report.append(String.format("%-10s %-20s %-15s %-15s\n",
                     "Employee ID", "Name", "Type", "Salary"));
        report.append("========================================================\n");

        double totalPayroll = 0.0;
        for (Employee emp : employees) {
            double salary = salaryService.calculateSalary(emp);
            totalPayroll += salary;

            report.append(String.format("%-10s %-20s %-15s Rs. %.2f\n",
                         emp.getEmpId(), emp.getName(),
                         emp.getEmployeeType(), salary));
        }

        report.append("========================================================\n");
        report.append(String.format("Total Payroll: Rs. %.2f\n", totalPayroll));
        report.append(String.format("Average Salary: Rs. %.2f\n",
                     salaryService.calculateAverageSalary(employees)));
        report.append(String.format("Highest Salary: Rs. %.2f\n",
                     salaryService.getHighestSalary(employees)));
        report.append(String.format("Lowest Salary: Rs. %.2f\n",
                     salaryService.getLowestSalary(employees)));

        return report.toString();
    }

    /**
     * Generate department-wise report
     * @return Department report as string
     */
    public String generateDepartmentReport(String deptName) {
        StringBuilder report = new StringBuilder();
        report.append("\n========== DEPARTMENT REPORT: ").append(deptName).append(" ==========\n");
        report.append("Generated on: ").append(java.time.LocalDate.now()).append("\n\n");

        List<Employee> deptEmployees = employeeRepository.searchByDepartment(deptName);

        if (deptEmployees.isEmpty()) {
            report.append("No employees in this department.\n");
            return report.toString();
        }

        report.append(String.format("%-10s %-20s %-20s %-15s\n",
                     "Employee ID", "Name", "Email", "Salary"));
        report.append("========================================================\n");

        double totalDeptPayroll = 0.0;
        for (Employee emp : deptEmployees) {
            double salary = salaryService.calculateSalary(emp);
            totalDeptPayroll += salary;

            report.append(String.format("%-10s %-20s %-20s Rs. %.2f\n",
                         emp.getEmpId(), emp.getName(), emp.getEmail(), salary));
        }

        report.append("========================================================\n");
        report.append(String.format("Total Employees: %d\n", deptEmployees.size()));
        report.append(String.format("Department Payroll: Rs. %.2f\n", totalDeptPayroll));

        return report.toString();
    }

    /**
     * Generate employee detail report
     * @param empId Employee ID
     * @return Employee detail report
     */
    public String generateEmployeeDetailReport(String empId) {
        StringBuilder report = new StringBuilder();

        Employee emp = employeeRepository.getEmployeeById(empId);

        report.append("\n========== EMPLOYEE DETAIL REPORT ==========\n\n");
        report.append(emp.getEmployeeDetails()).append("\n\n");
        report.append("Salary Details:\n");
        report.append("Base Salary: Rs. ").append(emp.getBaseSalary()).append("\n");
        report.append("Calculated Salary: Rs. ").append(
            String.format("%.2f", salaryService.calculateSalary(emp))).append("\n");

        if (emp.getPerformance() != null) {
            report.append("\n").append(emp.getPerformance().toString()).append("\n");
        }

        return report.toString();
    }

    /**
     * Generate summary report
     * @return Summary report
     */
    public String generateSummaryReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n========== SYSTEM SUMMARY REPORT ==========\n");
        report.append("Generated on: ").append(java.time.LocalDate.now()).append("\n\n");

        List<Employee> employees = employeeRepository.getAllEmployees();

        report.append("Total Employees: ").append(employees.size()).append("\n");
        report.append("Total Payroll: Rs. ").append(
            String.format("%.2f", salaryService.calculateTotalPayroll(employees))).append("\n");

        // Count by type
        int fullTime = 0, partTime = 0, contractor = 0;
        for (Employee emp : employees) {
            String type = emp.getEmployeeType();
            if ("FULLTIME".equals(type)) fullTime++;
            else if ("PARTTIME".equals(type)) partTime++;
            else if ("CONTRACTOR".equals(type)) contractor++;
        }

        report.append("\nEmployee Breakdown:\n");
        report.append("  Full-Time: ").append(fullTime).append("\n");
        report.append("  Part-Time: ").append(partTime).append("\n");
        report.append("  Contractor: ").append(contractor).append("\n");

        return report.toString();
    }
}

