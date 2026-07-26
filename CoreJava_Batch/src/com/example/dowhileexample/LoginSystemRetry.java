package com.example.dowhileexample;

import java.util.Scanner;

public class LoginSystemRetry {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        String password;
        do {
            System.out.print("Enter password: ");
            password = scanner.nextLine();
            attempts++;
            if (password.equals("admin123")) {
                System.out.println("Login successful!");
                break; //it will terminate the loop if the password is correct
            } else {
                System.out.println("Incorrect password. Try again.");
            }

        }while (attempts < 3);

        if(attempts == 3){
            System.out.println("Too many failed attempts. Access denied.");
        }
        scanner.close();
    }
}
