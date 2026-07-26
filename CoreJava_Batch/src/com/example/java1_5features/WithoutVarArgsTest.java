package com.example.java1_5features;

public class WithoutVarArgsTest {
    int total =0;
    public int sum(int a){
       return total += a;
    }
    public int sum(int a,int b){
        return total += (a+b);
    }

    public int sum(int a,int b, int c){
        return total += (a+b+c);
    }
    public static void main(String[] args) {
        WithoutVarArgsTest test = new WithoutVarArgsTest();
        int sum = test.sum(1, 2, 3);
        System.out.println("Sum of the Total "+sum);

    }
}
