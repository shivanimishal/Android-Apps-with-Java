package com.example.java;

public class Microphone {
    //String name = "XM56";
    //String colour = "Black";
    //int model = 56;
    private String name;
    String colour;
    private int model;

    //empty constructor - constructor overload (can have multiple constructors)
    public Microphone(){}

    //constructor
    public Microphone(String name_of_mic,String colour,int model){
        this.name = name_of_mic;
        this.colour = colour;
        this.model = model;
    }

    //Getters and setters
    //ctrl + N
    //from here
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }
    //to here
    //use get and set functions in main

    public void turnoff(){System.out.println("Turning off " + this.name);}
    public void turnOn(){System.out.println("Turning on " + this.name);}
    public void setVolume(){
        System.out.println("Setting volume on " + this.name); //this to access var
    }

    public String showDescription(){
        return ("Microphone name: " + this.name + "\nColour: " + this.colour + "\nModel number: " + model);
    }
}
