package com.example.inheritenceex;

public class Manager extends Employee{
    public Manager() {
        super();
    }
    public Manager(int empid, String name, double salary, String companyName) {
        super(empid, name, salary, companyName);
    }

    //    int managerid;
//    String managername;
//    double managersalary;
    //String companyName;
        void display(){
            System.out.println("manager id is "+getEmpid());
            System.out.println("manager name is "+getName());
            System.out.println("manager salary is "+getSalary());
            System.out.println("company name is "+getCompanyName());
        }
}
