package com.example.java8features;

public class Testmessage {

    public void display(String msg){
        System.out.println(msg);
    }

    public static void main(String[] args) {
        Testmessage testmessage = new Testmessage();
      //  Message m = msg -> testmessage.display(msg);

        Message m = testmessage::display;

        m.print("Welcome");
    }
}
