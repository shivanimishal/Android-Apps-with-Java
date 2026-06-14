package com.example.java;

public class Manager extends Employee{
    @Override //since same attribute exists in employee
    public double getAnnual_salary() {
        //return super.getAnnual_salary();
        return super.getAnnual_salary() + 20000;
    }

    //to String override
    @Override
    public String toString() {
        //return super.toString();
        return this.getFirst_name() + ", " +
                this. getLast_name() + ", " +
                this.getAnnual_salary();
    }
}
