package com.example;

import java.util.Scanner;

public class DecisionMaker {


    /// Control Flow - Making Decisions
    /// If-Else Statements (Decision Making)

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter your score: ");
        int score = scanner.nextInt();

        if (score >= 90) {
            System.out.println("Amazing! You got an A!");
        } else if (score >= 80) {
            System.out.println("Great! You got a B! ");
        } else if (score >= 70) {
            System.out.println("Not bad! You got a C");

        } else {
            System.out.println("Keep studyng, you will do better");
        }
        scanner.close();
    }
}
