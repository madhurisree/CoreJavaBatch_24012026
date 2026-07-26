package com.example.dowhileexample;

import java.util.Scanner;

public class BankMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double balance = 500.0; // Initial balance
        //this balance variable is initialized inside the loop, so it will reset to 1000.0 every time the loop runs. To maintain the balance across iterations, we should declare and initialize it outside the loop.
        do {
            System.out.println("Welcome to the Bank!");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            // Simulating user input for demonstration purposes
            //choice = (int) (Math.random() * 4) + 1; // Random choice between 1 and 4
            System.out.println("Please enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            System.out.println("User selected option: " + choice);

            switch (choice) {
                case 1:

                    System.out.println("Your balance is $"+balance);
                    break;
                case 2:
                    System.out.println("Enter Deposit amount");
                    double deposit = sc.nextDouble();
                    balance += deposit; // Update balance after deposit
                    System.out.println("Deposit successful.");
                    System.out.println("Your new balance is $"+balance);
                    break;
                case 3:
                    System.out.println("Enter Withdrawal amount");
                    double withdrawal = sc.nextDouble();
                    if (withdrawal > balance) {
                        System.out.println("Insufficient funds. Withdrawal failed.");
                    } else {
                        balance -= withdrawal; // Update balance after withdrawal
                        System.out.println("Withdrawal successful.");
                        System.out.println("Your new balance is $" + balance);
                    }

                    break;
                case 4:
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 4);
    }
}
