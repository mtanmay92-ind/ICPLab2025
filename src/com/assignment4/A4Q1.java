package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter a number: 154368
The number 154368 is divisible by 9.
*/
public class A4Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong();
        long original = n;
        long sum = 0;
        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }
        if (sum % 9 == 0)
            System.out.println("The number " + original + " is divisible by 9.");
        else
            System.out.println("The number " + original + " is not divisible by 9.");
        sc.close();
    }
}