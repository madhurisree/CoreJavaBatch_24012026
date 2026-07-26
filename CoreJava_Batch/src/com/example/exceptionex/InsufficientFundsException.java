package com.example.exceptionex;

public class InsufficientFundsException extends Exception {

    private static final long serialVersionUID = 1L;

    public InsufficientFundsException() {
        super("Insufficient funds for the transaction");
    }

    public InsufficientFundsException(String message) {
        super(message);
    }
}
