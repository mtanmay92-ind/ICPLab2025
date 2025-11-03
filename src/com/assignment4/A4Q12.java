package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter the base: 5
Enter the power: 4
5 to the power 4 is: 625
*/
public class A4Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base: ");
        long base = sc.nextLong();
        System.out.print("Enter the power: ");
        int exp = sc.nextInt();
        if (exp < 0) {
            System.out.println("Negative exponents not supported in this program.");
            sc.close();
            return;
        }
        long result = 1;
        for (int i = 0; i < exp; i++) result *= base;
        System.out.println(base + " to the power " + exp + " is: " + result);
        sc.close();
    }
}