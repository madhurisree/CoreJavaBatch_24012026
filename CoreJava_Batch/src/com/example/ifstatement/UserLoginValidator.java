package com.example.ifstatement;

public class UserLoginValidator {
    public static void main(String[] args) {
        String username = "admin1";
        String password = "password1232";

        if (username.equals("admin") && password.equals("password123")) {
            System.out.println("Login successful!");
        } else if (!username.equals("admin") ) {
            System.out.println("Invalid username.");
            if (!password.equals("password123")) {
                System.out.println("Invalid password from nested if.");
            }
        } else if (!password.equals("password123")) {
            System.out.println("Invalid password.");
        }
        else {
            System.out.println("Invalid username or password.");
        }
    }
}
