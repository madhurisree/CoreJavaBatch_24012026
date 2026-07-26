package com.example.collectionsexample;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class EmpSort implements Comparator<Object> {
    @Override
    public int compare(Object o1, Object o2) {
        EmployeeTest e1 = (EmployeeTest) o1;
        EmployeeTest e2 = (EmployeeTest) o2;
        if (e1.id > e2.id) {
            return 1; // if e1's id is greater than e2's id, then e1 should come after e2 in the sorted order
        } else if (e1.id < e2.id) {
            return -1;  // if e1's id is less than e2's id, then e1 should come before e2 in the sorted order
        }
        else
        {
            return 0; // if e1's id is equal to e2's id, then they are considered equal in the sorted order
        }
    }

    public static void main(String[] args) {

        EmployeeTest e1 = new EmployeeTest(1, "A");
        EmployeeTest e2 = new EmployeeTest(2, "B");
        EmployeeTest e3 = new EmployeeTest(2, "B");
        EmpSort empSort = new EmpSort();

        Set s = new TreeSet(empSort);
        System.out.println(s.add(e1));
        System.out.println(s.add(e2));
        System.out.println(s.add(e3)); // it will return false because e2 and e3 are considered equal in the sorted order
        System.out.println("Set "+s); // it will print the set in sorted order based on the id of the employee
        System.out.println(empSort.compare(e1, e2)); // it will return -1 1<2 so e1 should come before e2 in the sorted order
        System.out.println(empSort.compare(e2, e1)); // it will return 1 1>2 so e1 should come after e2 in the sorted order
        System.out.println(empSort.compare(e1, e1)); // it will return 0 1==1 so they are considered equal in the sorted order

    }

}
