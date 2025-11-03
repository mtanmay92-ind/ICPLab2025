package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter a number: 496
496 is a perfect number.
*/
public class A4Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n <= 1) {
            System.out.println(n + " is not a perfect number.");
            sc.close();
            return;
        }
        int sum = 1; // 1 is always a divisor (for n>1)
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) sum += i;
        }
        if (sum == n)
            System.out.println(n + " is a perfect number.");
        else
            System.out.println(n + " is not a perfect number.");
        sc.close();
    }
}