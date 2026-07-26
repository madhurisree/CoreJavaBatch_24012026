package com.example.scannerex;

import java.util.Scanner;

public class EmployeeSalaryAppEx {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter Number of Employees : ");
        int count = scanner.nextInt();
        scanner.nextLine(); //clear the buffer
        for (int i=1;i<=count;i++){
            System.out.println("\nEmployee "+i+" details");
            System.out.println("Enter Your Name :");
            String employeeName = scanner.nextLine();
            System.out.println("Enter Salary: ");
            double salary = scanner.nextDouble();
            double bonus = caluculateBonus(salary);
            double totalSalary = salary + bonus;
            scanner.nextLine(); //clear the buffer for next loop
            display(employeeName,salary,bonus,totalSalary);
        }
        scanner.close();
        System.out.println("\nprocess completed successfully");
    }
    private static double caluculateBonus(double salary){
        double bonus =0;
        if(salary > 50000){
            bonus = (salary * 0.30);
        } else if (salary > 30000) {
            bonus = (salary * 0.20);
        }else {
            bonus =(salary * 0.10);
        }
        return bonus;
    }
    private static void display(String emaployeename,double salary,double bonus,double totalSalary){
        System.out.println("Display Employee details");
        System.out.println("MY NAME IS "+emaployeename);
        System.out.println("MY SALRAY "+salary);
        System.out.println("MY BONUS "+bonus);
        System.out.println("TOTAL SALARY "+totalSalary);

    }
}
