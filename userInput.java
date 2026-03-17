package com.exp_6;
import java.util.Scanner;

public class userInput {
	public static void main(String[] args) {

        // Step 1: Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Step 2: Take input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Step 3: Calculate square
        int square = num * num;

        // Step 4: Display square
        System.out.println("Square of " + num + " is: " + square);

        // Step 5: Display multiplication table
        System.out.println("\nMultiplication Table of " + num + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        // Step 6: Close Scanner
        sc.close();
    }

}
