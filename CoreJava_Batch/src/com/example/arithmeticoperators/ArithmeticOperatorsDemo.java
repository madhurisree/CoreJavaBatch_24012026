package com.example.arithmeticoperators;

public class ArithmeticOperatorsDemo {

    public static void main(String[] args) {
        int a = 12;
        int b = 5;

        System.out.println("Operands: a=" + a + ", b=" + b);

        // Basic arithmetic
        System.out.println("Addition (+): " + (a + b));
        System.out.println("Subtraction (-): " + (a - b));
        System.out.println("Multiplication (*): " + (a * b));
        System.out.println("Division (/): " + (a / b) + " (integer division)");
        System.out.println("Division with decimals (/): " + (a / (double) b));
        System.out.println("Remainder (%): " + (a % b));

        // Unary plus and minus
        System.out.println("Unary plus (+a): " + (+a));
        System.out.println("Unary minus (-a): " + (-a));

        // Increment and decrement examples
        int preIncrement = ++a; // increment first, then read
        int postIncrement = a++; // read then increment
        int preDecrement = --b; // decrement first, then read
        int postDecrement = b--; // read then decrement

        System.out.println("After ++a (pre-increment): " + preIncrement + ", current a=" + a);
        System.out.println("After a++ (post-increment): " + postIncrement + ", current a=" + a);
        System.out.println("After --b (pre-decrement): " + preDecrement + ", current b=" + b);
        System.out.println("After b-- (post-decrement): " + postDecrement + ", current b=" + b);
    }
}
