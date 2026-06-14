package com.example.java;
//inheritance
public class MusicClass extends Microphone{
    int event_duration;

    public MusicClass(String name_of_mic, String colour, int model,int event_duration) {
        super(name_of_mic, colour, model); //imp
        this.event_duration = event_duration;
    }
}
