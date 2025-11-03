package com.assignment3;

import java.util.Scanner;
public class A3Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        // (a) Nested if–else
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0)
                    System.out.println(year + " is a Leap Year.");
                else
                    System.out.println(year + " is NOT a Leap Year.");
            } else
                System.out.println(year + " is a Leap Year.");
        } else
            System.out.println(year + " is NOT a Leap Year.");
        // (b) If–else if ladder
        if (year % 400 == 0)
            System.out.println(year + " is a Leap Year.");
        else if (year % 100 == 0)
            System.out.println(year + " is NOT a Leap Year.");
        else if (year % 4 == 0)
            System.out.println(year + " is a Leap Year.");
        else
            System.out.println(year + " is NOT a Leap Year.");

        // (c) Conditional operator
        System.out.println((year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) ?
            year + " is a Leap Year." : year + " is NOT a Leap Year.");
        sc.close();
    }
}