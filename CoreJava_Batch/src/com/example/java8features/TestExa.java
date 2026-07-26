package com.example.java8features;

 interface EmployeeFactory {
     EmployeeExam getEmployee();
}
class EmployeeExam{
    EmployeeExam(){
         System.out.println("Employee Object Created");
     }

}

public class TestExa{
    public static void main(String[] args) {
        //EmployeeFactory factory = () ->new EmployeeExam();
        EmployeeFactory factory = EmployeeExam::new;

        factory.getEmployee();
    }
}
