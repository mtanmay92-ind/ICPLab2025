package com.assignment3;

import java.util.Scanner;
public class A3Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a, b, c: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        // (a) Nested if–else
        if (a >= b) {
            if (a >= c)
                System.out.println("Largest number (nested if–else): " + a);
            else
                System.out.println("Largest number (nested if–else): " + c);
        } else if (b >= c)
            System.out.println("Largest number (nested if–else): " + b);
        else
            System.out.println("Largest number (nested if–else): " + c);
        // (b) If–else if ladder
        if (a >= b && a >= c)
            System.out.println("Largest number (if–else if ladder): " + a);
        else if (b >= a && b >= c)
            System.out.println("Largest number (if–else if ladder): " + b);
        else
            System.out.println("Largest number (if–else if ladder): " + c);
        // (c) Ternary operator
        int largest = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
        System.out.println("Largest number (ternary): " + largest);
        sc.close();
    }
}