package com.example;


/// Think of an array as a row of numbered lockers or an egg carton where each slot holds a single item.
///
/// Instead of creating ten separate variables to store ten different items, an array lets you group them all together under one single name.
/// 1. How It Works
///
///     The Box (The Array): Holds your list of items in a specific order.
///
///     The Slot Number (The Index): Every item gets a position number so you can find it instantly.
///
///     ⚠️ The Golden Rule of ArrayExplorer: In almost all programming languages, counting starts at 0, not 1!
///
///         Slot 0 = 1st item
///
///         Slot 1 = 2nd item
///
///         Slot 2 = 3rd item

public class ArrayExplorer {
    public static void main(String[] args) {
        //create an array
        String[] friends = {"Charles", "Liam", "Oreo", "Jenny"};

        //Access elements
        System.out.println("My first friend:" + friends[0]);

        //loop though all element
        System.out.println("\n My Friends: ");
        for (String friend : friends) { //enhanced for loop
            System.out.println(" " + friend);
        }


        //Arrays of numbers
        int[] numbers = new int[5];  //empty array of size 5
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 25;
        numbers[3] = 54;
        numbers[4] = 69;

        //Sum all numbers
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("\n Sum of numbers: " + sum);
    }
}
