package com.example;

import java.util.Scanner;

public class InteractiveProgram {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);   //create a scanner


        System.out.println("What is your name? ");
        String name = scanner.nextLine(); //read text

        System.out.println("How old are you ? ");
        int age = scanner.nextInt();  //read a number

        System.out.println("\n Nice to meet you " + name + "!");
        System.out.println(" You are " + age + " years old");

        scanner.close();    //close the scanner
    }

}
