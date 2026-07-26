package com.example.variables;

class Employee {
    public static String companyName="TCS";
    public static String collegeName;

    public int count =10;
    public String myName;

    static{
        collegeName="Sree Rama ENG College";
    }

    public Employee(){
        collegeName="JNTUA University";
    }

    public String getCollegeNameInsideNonStaticMethod(){
        return collegeName="AnnamaCharya ENG College";
    }

    public static String getCollegeName(){
       return collegeName="AnnamaCharya ENG College";
    }

    public void printMyName(String myName){
        System.out.println("My Name is :"+myName);
    }





    public static void main(String[] args){
        //System.out.println(Employee.companyName);
       // Employee.companyName="CTS";
        //System.out.println(Employee.companyName);
        //System.out.println(Employee.collegeName);
//        String collegeName1 = Employee.getCollegeName();
//        System.out.println(collegeName1);
        Employee employee1 = new Employee(); //object creation
        System.out.println(employee1.collegeName);
        System.out.println(employee1.getCollegeNameInsideNonStaticMethod());
        Employee employee2 = new Employee(); //object creation
        System.out.println(employee2.collegeName);
        System.out.println(employee1.getCollegeNameInsideNonStaticMethod());

        Employee employee3 = new Employee();
        System.out.println(employee3.count);

        Employee employee4 = new Employee();
       employee4.printMyName("Sreenivasa Raju");

    }


}
