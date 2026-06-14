package com.example.lib;

public class Employee {
    private String name;
    private int idNumber;
    private String dept;
    private String designation;
    private double monthly_salary;

    public Employee(String name, int idNumber, String dept, String designation, double monthly_salary) {
        this.name = name;
        this.idNumber = idNumber;
        this.dept = dept;
        this.designation = designation;
        this.monthly_salary = monthly_salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getMonthly_salary() {
        return monthly_salary;
    }

    public void setMonthly_salary(double monthly_salary) {
        this.monthly_salary = monthly_salary;
    }
}
