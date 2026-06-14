package com.example.lib;

public class Employer {
    private String name;
    private String location;

    public Employer(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public Employer() {}

    public void employeeDetails(Employee employee) {
        System.out.println("ID: " + employee.getIdNumber()
                + " Name: " + employee.getName()
                + " Department: " + employee.getDept()
                + " Position: " + employee.getDesignation()
                + " Monthly Salary: " + employee.getMonthly_salary());
    }

    public void annual_bonus(Employee employee){
        double annualBonus = (employee.getMonthly_salary() * 0.15) * 11;
        System.out.println("Annual bonus for " + employee.getName() + " is " + annualBonus);
    }

    public boolean areRelated(Employee employeeA, Employee employeeB){
        if (employeeA.getName() == employeeB.getName()){
            return true;
        }
        else
            return false;
    }
}
