package com.example.commandlinearguments;

public class LoginApp {
    public static void main(String[] args) {
        if(args.length != 3){
            System.out.println("Usage java LoginApp<username><password><qa>");
            return;
        }
        String username = args[0];
        String password = args[1];
        String env = args[2];
        System.out.println("User Name : "+username);
        System.out.println("Env Name : "+ env);
        if(password.equals("admin123")){
            System.out.println("Login Successful");
        }else{
            System.out.println("Invaid password");
        }

    }
}
