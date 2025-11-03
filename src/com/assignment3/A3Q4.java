package com.assignment3;

import java.util.Scanner;
public class A3Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int comp = (int)(Math.random() * 9) + 1;
        System.out.print("Enter user number (1-9): ");
        int user = sc.nextInt();
        System.out.println("Computer guesses: " + comp);
        if (user == comp)
            System.out.println("You got it right");
        else if (Math.abs(user - comp) == 1)
            System.out.println("Almost got it");
        else
            System.out.println("You got it wrong");
        sc.close();
    }
}