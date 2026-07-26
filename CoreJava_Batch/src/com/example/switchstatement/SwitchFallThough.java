package com.example.switchstatement;

public class SwitchFallThough {
    public static void main(String[] args) {
        int number = 2;
        switch (number) {
            case 1:
                System.out.println("Case 1");
            case 2:
                System.out.println("Case 2");
            case 3:
                System.out.println("Case 3");
                break;
            default:
                System.out.println("Default case");
        }
    }
}
