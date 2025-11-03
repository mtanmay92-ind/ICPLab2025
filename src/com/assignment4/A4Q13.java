package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter the range (N): 10
The sum of all multiples of 3 or 5 below 10 is: 23
*/
public class A4Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range (N): ");
        int N = sc.nextInt();
        long sum = 0;
        for (int i = 1; i < N; i++) {
            if (i % 3 == 0 || i % 5 == 0) sum += i;
        }
        System.out.println("The sum of all multiples of 3 or 5 below " + N + " is: " + sum);
        sc.close();
    }
}