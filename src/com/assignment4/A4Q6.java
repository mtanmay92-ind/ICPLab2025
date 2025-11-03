package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter a number: 121
Reversed number: 121
121 is a palindrome.
*/
public class A4Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong();
        long original = n;
        long rev = 0;
        while (n != 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        System.out.println("Reversed number: " + rev);
        if (rev == original)
            System.out.println(original + " is a palindrome.");
        else
            System.out.println(original + " is not a palindrome.");
        sc.close();
    }
}