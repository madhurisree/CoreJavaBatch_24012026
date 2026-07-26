package com.example.inheritenceex;

public class HR extends Employee {

    public HR() {
        super();
    }
    public HR(int empid, String name, double salary, String companyName) {
        super(empid, name, salary, companyName);
    }

    //    int hrid;
//    String hrname;
//    double hrsalary;
    //String comanyname;
    void display(){
        System.out.println("hr id "+getEmpid());
        System.out.println("hr name "+getName());
        System.out.println("hr salary "+getName());
        System.out.println("hr company name "+getCompanyName());
    }
}
