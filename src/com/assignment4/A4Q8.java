package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter the first number: 56
Enter the second number: 98
GCD of 56 and 98 is 14.
*/
public class A4Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        int x = Math.abs(a);
        int y = Math.abs(b);
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        System.out.println("GCD of " + a + " and " + b + " is " + x + ".");
        sc.close();
    }
}