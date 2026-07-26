package com.example.scannerex;

import java.util.Scanner;


public class EmployeeSalaryApp {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter number Of Employees");
        int count = scanner.nextInt();
        scanner.nextLine();//clear the buffer size
        for(int i=0;i<=count;i++){
            System.out.println("\nEmployee "+(i+1)+" Details");
            System.out.println("Enter Employee Name : ");
            String name = scanner.nextLine();
            System.out.println("Enter Salary: ");
            double salary = scanner.nextDouble();

            double bonus = caluculateBonus(salary);
            double total = salary+bonus;

            System.out.println("Bonus : "+bonus);
            System.out.println("Total Salary : "+total);
            scanner.nextLine(); //clear buffer for next loop

        }
        scanner.close();
        System.out.println("\n process competed successfuly");

    }

    private static double caluculateBonus(double salary) {
        double bonus =0;
        if(salary >= 50000){
            bonus = salary * 0.20;
        }
        else if(salary >= 30000){
            bonus = salary * 0.10;
        }else {
            bonus = salary * 0.5;
        }
        return bonus;
    }


}
