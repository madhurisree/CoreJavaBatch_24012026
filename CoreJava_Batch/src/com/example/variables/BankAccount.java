package com.example.variables;

public class BankAccount {
        long accountNumber;
        String accountHolderName;
        double balance;

    void deposit(double amount){
        balance += amount;
    }

    void withdraw(double amount){
        balance -= amount;
    }

    void display(){
        System.out.println(accountHolderName + " Balance = " + balance);
    }

    public static void main(String[] args){
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 101;
        acc1.accountHolderName = "Ram";
        acc1.balance = 5000;

        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 102;
        acc2.accountHolderName = "Krishna";
        acc2.balance = 10000;

        acc1.deposit(2000);
        acc2.withdraw(3000);

        acc1.display();
        acc2.display();

        double money = 0.1 + 0.2;
        System.out.println(money);
        double weight = 65.987654321;
        double distance = 1234.56789;
        System.out.println(weight+distance);

    }


}
