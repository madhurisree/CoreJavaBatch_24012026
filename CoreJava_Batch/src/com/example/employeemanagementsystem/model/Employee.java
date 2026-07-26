package com.example.employeemanagementsystem.model;

import com.example.employeemanagementsystem.util.ValidationUtil;

/**
 * Abstract Employee class - Demonstrates Abstraction and Encapsulation
 * Base class for all types of employees
 */
public abstract class Employee {

    // Private fields - Encapsulation
    private String empId;
    private String name;
    private String email;
    private String phone;
    private double baseSalary;
    private Department department;
    private Address address;
    private Performance performance;
    private String dateOfJoining;
    private String employeeType;

    // Constructor
    public Employee(String empId, String name, String email, String phone,
                    double baseSalary, Department department, Address address, String employeeType) {
        setEmpId(empId);
        setName(name);
        setEmail(email);
        setPhone(phone);
        setBaseSalary(baseSalary);
        setDepartment(department);
        setAddress(address);
        this.employeeType = employeeType;
        this.dateOfJoining = java.time.LocalDate.now().toString();
    }

    // Getters and Setters with validation

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        ValidationUtil.validateId(empId);
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        ValidationUtil.validateName(name);
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        ValidationUtil.validateEmail(email);
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        ValidationUtil.validatePhone(phone);
        this.phone = phone;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        ValidationUtil.validateSalary(baseSalary);
        this.baseSalary = baseSalary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        this.department = department;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }
        this.address = address;
    }

    public Performance getPerformance() {
        return performance;
    }

    public void setPerformance(Performance performance) {
        this.performance = performance;
    }

    public String getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(String dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    /**
     * Abstract method - must be implemented by subclasses
     * Demonstrates Polymorphism
     * @return calculated salary
     */
    public abstract double calculateSalary();

    /**
     * Abstract method - must be implemented by subclasses
     * @return employee type description
     */
    public abstract String getEmployeeTypeDescription();

    /**
     * Apply bonus to employee - can be overridden in subclasses
     * @param bonusPercentage Bonus percentage
     * @return bonus amount
     */
    public double applyBonus(double bonusPercentage) {
        double bonus = (baseSalary * bonusPercentage) / 100;
        return bonus;
    }

    /**
     * Get complete employee details
     * @return employee information
     */
    public String getEmployeeDetails() {
        return "Employee ID: " + empId + "\n" +
               "Name: " + name + "\n" +
               "Email: " + email + "\n" +
               "Phone: " + phone + "\n" +
               "Base Salary: Rs. " + baseSalary + "\n" +
               "Department: " + department.getDeptName() + "\n" +
               "Address: " + address + "\n" +
               "Type: " + getEmployeeTypeDescription() + "\n" +
               "Date of Joining: " + dateOfJoining;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId='" + empId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", baseSalary=" + baseSalary +
                ", type='" + employeeType + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return empId.equals(employee.empId);
    }

    @Override
    public int hashCode() {
        return empId.hashCode();
    }
}

