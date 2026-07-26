package com.example.java1_5features;

public class WithVarArgsTest {
    int total =0;
    public int sum(int... nums){
       for(int n : nums){
           total += n;

       }
       return total;
    }
    public static void main(String[] args) {
        WithVarArgsTest test = new WithVarArgsTest();
        int sum = test.sum(1, 2,4,5,6);
        System.out.println("Sum of the Total "+sum);

    }
}
