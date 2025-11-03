package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Guess the number between 1 and 10!
Enter your guess: 7
Too high, try again.
Enter your guess: 3
Too low, try again.
Enter your guess: 5
Good guess!
*/
public class A4Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int target = (int)(Math.random() * 10) + 1;
        System.out.println("Guess the number between 1 and 10!");
        int guess;
        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            if (guess > target)
                System.out.println("Too high, try again.");
            else if (guess < target)
                System.out.println("Too low, try again.");
            else
                System.out.println("Good guess!");
        } while (guess != target);
        sc.close();
    }
}