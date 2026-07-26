package com.example.operators;

public class LoginAttemptEx {
    public static void main(String[] args) {
        int attempts =3;
        boolean isReached =false;
        while (!isReached){
            if(attempts == 0){
                System.out.println("Your account got locked");
                break;
            }
            attempts--;
        }

    }
}
