package com.example.scannerex;

import java.util.Scanner;

public class ScannerEx {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("My Name is : "+name);
        System.out.println("Enter your age :");
        int age = scanner.nextInt();
        System.out.println("My Age : "+age);
        System.out.println("Enter your blood group");
        scanner.nextLine();
        String bloodGroup = scanner.nextLine();
        System.out.println("My blood Group "+bloodGroup);
        System.out.print("Enter your percentage: ");
        double percentage = scanner.nextDouble();

        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);

        //scanner.close();

    }
}
