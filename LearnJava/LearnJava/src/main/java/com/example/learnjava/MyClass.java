package com.example.learnjava;

public class MyClass {
    public static void main(String[] args) //equivalent to def init
    {

        System.out.println("Hello World!");
        String name = "Shivani"; //case-sensitive, single quotes and double quotes are not interchangeable
        System.out.println(name);
        int age = 26; //end every line with ;
        long bigNumber = 9999999999L; //add L for long
        float Celsius = 45.9f; //add f for float
        double Fahrenheit = 45.9;
        System.out.println("Hello! My name is " + name + " and I'm " + age + " years old.");
        //different datatypes can be passed through print together
        //int - 32 b, byte - 8 b, short - 16 b, char - 16 b (b - bits)
        byte myByte = 127; //limit
        short myShort = 289; //limit
        char letter = 'c'; //double quotes cannot be used
        boolean isTall = true;
        int a = 20;
        int b = 34;
        System.out.println(a/b); //gives 0
        double x = 20;
        double y = 34;
        System.out.println(x/y);
        double remainder = a%b;
        while (a < 40){
            if (a < b) //requires parenthesis (a != b)
            {
                System.out.println("Running...");
            }
            else
            {
                System.out.println("Not Running...");
            }
            a = a + 5;
            System.out.println(a);
        }
        //value of a changes
        //and - &&. or - ||
        //if ((!isTall) || (a > 30))
        if ((!isTall) && (a > 30))
        {
            System.out.println("In if loop");
        }
        else{
            System.out.println("In else loop");
        }
        //for
        for (int i = 0; i < 5; i++) //if i is initialized outside - (; i < 5; i++)
        {
            if (i == 0){
                System.out.println("I have jumped once!");
            }
            else if (i == 1){
                System.out.println("I have jumped twice!");
            }
            else if (i == 2){
                System.out.println("I have jumped thrice!");
            }
            else{
                System.out.println("I have jumped " + (i+1) + " times!");
            }
            //System.out.println("This is the end...");
        }
        //case statements
        for (int i = 0; i < 5; i++) //if i is initialized outside - (; i < 5; i++)
        {
            switch (i)
            {
                case 0:
                    System.out.println("I have jumped once!");
                    break; //add break
                case 1:
                    System.out.println("I have jumped twice!");
                    break;
                case 2:
                    System.out.println("I have jumped thrice!");
                    break;
                default:
                    System.out.println("I have jumped " + (i+1) + " times!");
                    break;
            }
        }
        //ATM program
        String command = "Deposit";
        int balance = 1000;
        int amount = 100;
        switch (command){
            case "Withdraw":
                balance -= amount;
                break;
            case "Deposit":
                balance += amount;
                break;
            default:
                System.out.println("Please choose a valid command!");
                break;
        }
        System.out.println("New balance is "+ balance);
        //do-while loop
        int counter = 1;
        int limit = 5;
        do{
            System.out.println("Keep counting..");
            counter+=1;
        }
        while (counter < limit);
        //do while runs once even after condition evaluates to false
        //methods eg - main
        ShowName("Aryan");
        ShowName(name);
        System.out.println(addNum(a,b));
        int result = addNum(4,5);
        System.out.println(result + 10);
    }

    //create new method within same class
    public static void ShowName(String name) //can have no arguments
    {
        System.out.println("From method ShowName: " + name);
    }
    //public static void ShowName(String name, int age)
    //void - no return

    //method with return
    public static int addNum(int a, int b) //returns type needs to be int
    {
        return (a+b); //needs a print statement when method is called
    }
}