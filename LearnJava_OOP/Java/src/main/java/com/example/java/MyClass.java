package com.example.java;

public class MyClass {
    public static void main(String[] args) {
        //System.out.println("Test");
        //class - blueprint
        //attributes - properties (eg - colour, name, type)
        //methods - things it can do (eg - turnon(),turnoff(),mute())

        Microphone microphone = new Microphone("XM56","Black",56); //object in class
        System.out.println(microphone.colour);
        microphone.turnoff();
        System.out.println(microphone.showDescription());

        Microphone newMic = new Microphone("BlueYeti","Pink",15); //new object
        //newMic.colour = "Pink";
        //newMic.name = "BlueYeti";
        //newMic.model = 15;
        System.out.println(newMic.colour);
        newMic.setColour("Blue");
        newMic.setVolume();
        newMic.colour = "Orange";
        newMic.setName("White Yeti");

        System.out.println(newMic.showDescription());

        MusicClass classical_music = new MusicClass("GHMic","Red",987,120);
        //System.out.println(classical_music.model);
        System.out.println(classical_music.getModel());
        System.out.println(classical_music.event_duration);

        Microphone MI6 = new Microphone(); //overloading constructor
        MI6.setName("XM60");
        System.out.println(MI6.getName());

        System.out.println(Math.abs(-90));
        System.out.println(Math.PI);
    }
}