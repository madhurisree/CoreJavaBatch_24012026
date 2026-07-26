package com.example.exceptionex.ATMException;



public class ATM {
    int balance =1000;

    public void withdraw(int amount) throws InSufficientFundsException {
        if(amount > balance){
            throw new InSufficientFundsException("Insufficient funds. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }
}
