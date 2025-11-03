package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter the value of N: 10
Sum of all even numbers = 30
Product of all odd numbers = 945
*/
public class A4Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N: ");
        int N = sc.nextInt();
        long sumEven = 0;
        long prodOdd = 1;
        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) sumEven += i;
            else prodOdd = prodOdd*=i;
        }
        System.out.println("Sum of all even numbers = " + sumEven);
        System.out.println("Product of all odd numbers = " + prodOdd);
        sc.close();
    }
}