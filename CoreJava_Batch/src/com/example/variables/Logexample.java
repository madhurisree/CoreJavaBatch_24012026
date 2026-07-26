package com.example.variables;
public class Logexample {
    private static int activeUsers =0;

    public Logexample(){
        activeUsers++;
    }

    public void logout() {
        activeUsers--;
    }

    public static void main(String[] args ){
        Logexample logexample=new Logexample();
        //logexample.logout();
        Logexample logexample2=new Logexample();

        Logexample.activeUsers=5;
        System.out.println(activeUsers);
    }


}
