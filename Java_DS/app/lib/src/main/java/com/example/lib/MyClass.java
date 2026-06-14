package com.example.lib;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class MyClass {
    public static void main(String[] args) {
        //System.out.println("Hi!");
        //arrays in Java - only one datatype allowed per array
        int[] myArray = {1,33,4,12};
        System.out.println(myArray[1]);
        String[] names = {"James","John","Anthony","Niraj"};
        //System.out.println(names[3]);
        for (String name : names) {
            System.out.println(name);
        }
        //for (int i = 0; i < 4; i++){
        /*for (int i = 0; i < names.length; i++){
            System.out.println(names[i]);
        }*/
        int[] newArray = new int[4]; //to pass length of array
        newArray[0] = 12;
        newArray[1] = 13;
        newArray[2] = 133;
        newArray[3] = 122;
        //newArray[4] = 113;
        System.out.println(newArray[3]);

        //arraylists - can take multiple data types if type is not defined initially
        //ArrayList<String> name = new ArrayList<>(); //type defined
        ArrayList name = new ArrayList();
        name.add(1);
        name.add(2);
        name.add("Hello");
        System.out.println(name);
        name.remove("Hello");
        //name.remove(2);
        name.remove(Integer.valueOf(2));
        System.out.println(name);
        name.add("James");
        name.add("Chicago");
        name.remove(0);
        //System.out.println(name);
        //System.out.println(name.get(0)); //index
        for (int i = 0; i < name.size(); i++){
            System.out.println("Looping: " + name.get(i));
        }
        for (Object array_list_names : name) {
            System.out.println("Looping shortcut: " + array_list_names);
        }

        //passing arrays as method parameters
        int[] numbers = {12,0,34,100,34,2,3,5,10,78,69,12349};
        multiples_of_three(numbers);
        int[] num = {};
        multiples_of_three(num);

        //objects as method parameters - Employer and Employee classes
        Employer bank = new Employer();
        Employee Jenna = new Employee(
                "Jenna Lassoft",
                324587,
                "HR",
                "Recruiter",
                4500.89
        );
        Employee Lance = new Employee(
                "Lance K.",
                3245377,
                "IT",
                "IT/Support",
                3800.59
        );
        bank.annual_bonus(Jenna);
        boolean related = bank.areRelated(Jenna,Lance); //should be based on last name
        System.out.println(related);
        bank.employeeDetails(Lance);

        //hashmaps - key-value pairs
        //int - primitive data type, Integer - Object
        //key type, value type
        HashMap<String,Integer> gameStats = new HashMap<>();
        gameStats.put("James",100);
        gameStats.put("Ruth",457);
        gameStats.put("Carolina",679);
        System.out.println(gameStats);
        System.out.println(gameStats.get("Ruth")); //pass key to get value
        //gameStats.clear(); //to empty hashmap
        //gameStats.remove("James");
        System.out.println(gameStats.size());
        //for-each loop - iterating through hashmap
        for (String item: gameStats.keySet()) //for each element returned based on keys,
            // it is added to item
        {
            System.out.println(item); //gives keys
        }
        for (int item: gameStats.values())
        {
            System.out.println(item); //gives values
        }
        for (String item: gameStats.keySet()) //for key-value pair
        {
            System.out.println("key: " + item + " value: " + gameStats.get(item)); //gives keys
        }
        //duplicate keys not allowed

        //sorting arrays
        //referencing array from top
        for (int i = 0; i < myArray.length; i++) {
            System.out.println(myArray[i]);
        }
        Arrays.sort(myArray);
        System.out.println("Now sorting...");
        for (int i = 0; i < myArray.length; i++) {
            System.out.println(myArray[i]);
        }

        String[] arr = {"John","James","Jim","Jonathan"};
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        Arrays.sort(arr);
        System.out.println("Now sorting...");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    
    public static void multiples_of_three(int[] num){
        if (num.length > 0){
            for (int i = 0; i < num.length; i++) {
                if (num[i]%3 == 0){
                    System.out.println(num[i] + " is a multiple of 3.");
                }
                else{
                    System.out.println("X " + num[i] + " is not a multiple of 3.");
                }
            }
        }
        else{
            System.out.println("Empty array!");
        }
    }
}