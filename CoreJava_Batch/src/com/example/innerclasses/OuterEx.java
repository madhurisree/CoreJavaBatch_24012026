package com.example.innerclasses;

public class OuterEx {
    void showMessage(){
        int number=10;
       class Local{
           void display(){
               System.out.println("The number is: "+number);
           }
       }
       Local local = new Local();
       local.display();
    }
}
