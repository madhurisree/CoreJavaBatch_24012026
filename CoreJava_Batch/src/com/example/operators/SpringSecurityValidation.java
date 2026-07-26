package com.example.operators;

public class SpringSecurityValidation {
    public static void main(String[] args) {
        String role ="ADMIN";
        boolean isAccountActive=true;
        if(role == "ADMIN" && isAccountActive){
            System.out.println("Dashboard Access");
        }else{
            System.out.println("Access is denied");
        }
    }
}
