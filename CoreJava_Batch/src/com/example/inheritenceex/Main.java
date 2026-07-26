package com.example.inheritenceex;

public class Main {
    public static void main(String[] args) {
//        B b= new B();
//        System.out.println(b.i);
//        System.out.println(b.j);
//            b.display();
        Developer developer = new Developer(101,"Sreenu",1000,"HCL");
        Developer developer1 = new Developer();
        developer1.setEmpid(1001);
        developer1.setName("Madhu");
        developer1.setSalary(10000);
        developer1.setCompanyName("TCS");
         System.out.println(developer1.getEmpid());
         System.out.println(developer1.getName());
         System.out.println(developer1.getSalary());
         System.out.println(developer1.getCompanyName());
         System.out.println("********************");

//        developer.empid=101;
//        developer.name="Sreenu";
//        developer.salary=1000;
//        developer.companyName="HCL";
        developer.displayDeveloperDetails();

        Manager manager = new Manager(102,"Hemanth",1000,"HCL");
//        manager.empid=101;
//        manager.name="Hemanth";
//        manager.salary=1000;
//        manager.companyName="HCL";
        manager.display();

        HR hr = new HR(103,"Supriya",1000,"hjkjkjj");
//        hr.empid=101;
//        hr.name="Supriya";
//        hr.salary=1000;
//        hr.companyName="hjkjkjj";
        hr.display();



    }
}
