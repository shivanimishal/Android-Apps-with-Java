package com.example.java;

public class Main {
    public static void main(String[] args) {
        Person James = new Person();
        James.setFirst_name("James");
        James.setAge(35);
        Person Selena = new Person("Selena","Gomez",32);
        System.out.println(Selena.getAge());
        System.out.println(James.getAge());

        Employee employee = new Employee();
        employee.setFirst_name("Mark");
        employee.setAge(48);
        System.out.println(employee.getAge());
        employee.setEmployee_id(456789);
        employee.setAnnual_salary(100000);
        System.out.println(employee.getAnnual_salary());

        Manager manager = new Manager();
        manager.setFirst_name("Clark");
        manager.setAnnual_salary(200000);
        System.out.println(manager.getAnnual_salary());

        System.out.println(manager);
        //to string override converts output from memory location to custom output

        //String is an Object, not a primitive data type (eg - int)
    }
}
