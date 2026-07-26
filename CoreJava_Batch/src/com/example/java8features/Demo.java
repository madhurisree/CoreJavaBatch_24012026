package com.example.java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Demo {

    public static void main(String[] args) {
        EmployeeEx emp = new EmployeeEx(101,"Tulasi",50000);
        Predicate<EmployeeEx> eligible = e->e.salary>50000;

        Function<EmployeeEx,Double> bonus = e->  e.salary+0.10;

        Consumer<EmployeeEx> display = e->
            System.out.println(e.name + " Bonus = " +
                    bonus.apply(e));

            if (eligible.test(emp)) {
                display.accept(emp);
            }

    }
}
