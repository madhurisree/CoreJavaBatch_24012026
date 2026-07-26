package com.example.exceptionex.ATMException;

import com.example.exceptionex.InsufficientFundsException;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM(); // Initialize ATM with a balance of 1000

        try {
            atm.withdraw(500); // Withdraw 500, should succeed
            System.out.println("Withdrawal successful. Remaining balance: " );

            atm.withdraw(600); // Withdraw 600, should throw InsufficientFundsException
        } catch (InSufficientFundsException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }
}
