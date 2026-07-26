package com.example.encapsulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    //private fields - "encapsulated" data "locked" inside the class
    private final String accountNumber;
    private double balance;
    private String hashedPin;
    private boolean isBlocked;
    private final List<String> transactionHistory = new ArrayList<>();
    //constructor to initialize the account
    public BankAccount(String accountNumber,double intializebalance, String pin) {
        if(intializebalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        if(pin == null) {
            throw new IllegalArgumentException("PIN cannot be null");
        }

        this.accountNumber = accountNumber;
        this.hashedPin = hashPin(pin);
        this.balance = intializebalance;
        this.isBlocked = false;
    }

    //getter read only, safe access to account number
    public double getBalance() {
        if(isBlocked) {
            throw new IllegalStateException("Account is blocked");
        }
        return balance;
    }
    //no setBalance() directly must go through deposit or withdraw methods to modify balance
    public void  deposit(double amount) {
        if(isBlocked) {
            throw new IllegalStateException("Account is blocked");
        }
        if(amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
    }
    public void withdraw(double amount, String pin) {
        if(isBlocked) {
            throw new IllegalStateException("Account is blocked");
        }
        if(!verifyPin(pin)) {
            throw new SecurityException("Invalid PIN");
        }
        if(amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if(amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
        transactionHistory.add("Withdrew: " + amount);
    }
    public boolean verifyPin(String pin) {
        return this.hashedPin.equals(hashPin(pin));
    }
    public void blockAccount() {
        this.isBlocked = true;
        transactionHistory.add("ACCOUNT BLOCKED");
    }
    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }
    private String hashPin(String pin) {
        //bycriptographic hashing should be used in real applications, this is just a simple example
        return Integer.toHexString(pin.hashCode());
    }
}
