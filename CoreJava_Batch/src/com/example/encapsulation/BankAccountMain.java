package com.example.encapsulation;

public class BankAccountMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-001", 1000.0, "7432");
        System.out.println("Balance: " + account.getBalance());
        account.deposit(500.0);
        System.out.println("Balance after deposit: " + account.getBalance());
        account.withdraw(200.0, "7432");
        System.out.println("Balance after withdrawal: " + account.getBalance());

        //account.balance = 5000.0; // This will cause a compilation error due to private access
        System.out.println(account.getTransactionHistory());
    }
}
