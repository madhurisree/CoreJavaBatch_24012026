package com.example.whileloopex;

public class WhileUserInput {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String input = "";

        while (!input.equalsIgnoreCase("exit")) {
            System.out.print("Enter something (type 'exit' to quit): ");
            input = scanner.nextLine();
            System.out.println("You entered: " + input);
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}
