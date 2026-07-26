package com.example.scannerex;

import java.util.Scanner;

public class ScannerExamle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //scanner object creation
        System.out.println("Enter your name : ");
        //String name = scanner.nextLine(); //it can print entire sentence including s[paces
        String name = scanner.next(); //it can print only one word from the senetence
        System.out.println("My name is : "+name);
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("My age is "+age);
        System.out.println("Enter your blood group");
        scanner.nextLine();
        String groupname = scanner.nextLine();
        System.out.println("My blood group :"+groupname);


    }
}
