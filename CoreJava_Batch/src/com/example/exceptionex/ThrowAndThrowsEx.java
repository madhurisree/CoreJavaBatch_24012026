package com.example.exceptionex;

public class ThrowAndThrowsEx {
    void validateAge(int age) throws IllegalArgumentException {
        if(age < 18) {
            throw new IllegalArgumentException("Age must be at least 18");
        }
    }
    public static void main(String[] args) {
        ThrowAndThrowsEx example = new ThrowAndThrowsEx();
       example.validateAge(16);
    }
}
