package com.example;

public class LoopsFun {
    public static void main(String[] args) {
        //For loop - when you knw how mny times
        System.out.println(" Counting to 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }


        System.out.println("\n\n Multiplication Table:");
        //Nested loop (loop inside a loop)
        for (int x = 1; x <= 5; x++) {
            for (int y = 1; y <= 5; y++) {
                System.out.println((x * y) + "\t");
            }
            System.out.println(); //new line
        }

        // WHILE loop - when you don't know how many times

        System.out.println("\n Countdown");
        int countdown = 5;
        while (countdown > 0) {
            System.out.println(countdown + "...");
            countdown--;
        }
        System.out.println("Blass off");
    }
}
