package com.example.operators;

public class AssignmentOperatorsDemo {
    public static void main(String[] args) {
        int balance = 0; // = assign initial value

        balance += 500;  // add & assign: deposit
        balance =balance+500;
        System.out.println("After deposit: " + balance);

        balance -= 120;  // subtract & assign: spend
        System.out.println("After purchase: " + balance);

        balance *= 2;    // multiply & assign: promotional double
        balance = balance * 2;
        System.out.println("After promo double: " + balance);

        balance /= 4;    // divide & assign: split into four wallets
        balance = balance/4;
        System.out.println("After splitting: " + balance);
    }
}
