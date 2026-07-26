package com.example.exceptionex.ATMException;

public class InSufficientFundsException extends Exception {
    public InSufficientFundsException() {
        super("Insufficient funds in the account");
    }

    public InSufficientFundsException(String message) {
        super(message);
    }
}
