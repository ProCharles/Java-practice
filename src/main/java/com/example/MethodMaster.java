package com.example;


/// Methods - Organizing Your Code
///
/// Methods are like reusable recipes:
public class MethodMaster {
    public static void main(String[] args) {
        // Call our methods
        greetUser("Biscuit");


        int sum = addNumbers(4, 6);
        System.out.println("5 + 7 = " + sum);


        boolean isEven = checkIfEven(10);
        System.out.println("Is 10 even? " + isEven);
    }

    // Method that says hello (void = no return value)
    public static void greetUser(String name) {
        System.out.println("Hello " + name + " ! ");
    }

    // Method that returns a value
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // Method that returns boolean
    public static boolean checkIfEven(int number) {
        return number % 2 == 0;
    }
}
