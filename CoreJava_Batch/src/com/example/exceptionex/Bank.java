package com.example.exceptionex;

public class Bank {
    public void withdraw(double amount) throws InsufficientFundsException {
        double balance = 1000.0; // Example balance
        if (amount > balance) {
            String message = "Attempted to withdraw $" + amount + " with only $" + balance + " available.";
            throw new InsufficientFundsException("Withdrawal amount exceeds available balance.");
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: $" + balance);
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        try {
            bank.withdraw(1500.0); // This will throw an exception
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
