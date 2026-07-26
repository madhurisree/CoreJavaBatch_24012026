package com.example.inheritenceex;

public class Employee {
    private int empid;
    private String name;
    private double salary;
    private String companyName;

    public Employee() {
        super();
    }
    public Employee(int empid, String name, double salary, String companyName) {
        this.empid = empid;
        this.name = name;
        this.salary = salary;
        this.companyName = companyName;
    }
    //setter methods
    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public int getEmpid() {
        return empid;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getCompanyName() {
        return companyName;
    }

    void work(){
        System.out.println("Employee is working");
    }
}
