package com.example;

import java.util.Random;
import java.util.Scanner;

public class MiniProject_NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        int secretNumber = random.nextInt(100) + 1; //1-100
        int attempts = 0;
        int guess = 0;


        System.out.println("Welcome to the Guessing Game !");
        System.out.println("I am thinking of a number between 1 and 100.");
        System.out.println("Can you guess it ?\n");

        while (guess != secretNumber) {
            System.out.println("Enter your guess:");
            guess = scanner.nextInt();
            attempts++;
            if (guess < secretNumber) {
                System.out.println("Too low! Try higher");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try lower");
            } else{
                System.out.println("Congratulations");
                System.out.println(" You got it in "+ attempts);
                System.out.println("you are a genius ");
            }
        }
        scanner.close();
    }
}
