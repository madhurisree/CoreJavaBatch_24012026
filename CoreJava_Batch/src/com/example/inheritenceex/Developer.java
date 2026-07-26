package com.example.inheritenceex;

public class Developer extends Employee{
    public Developer() {
       //super();
    }
    public Developer(int empid, String name, double salary, String companyName) {
        //super(empid, name, salary, companyName);
    }

    //    int developerId;
//    String developerName;
//    double salary;
    //String companyName;
    void displayDeveloperDetails(){
        System.out.println("Developer ID: "+getEmpid());
        System.out.println("Developer Name: "+getName());
        System.out.println("Developer Salary: "+getSalary());
        System.out.println("Company Name: "+getCompanyName());
    }
}
