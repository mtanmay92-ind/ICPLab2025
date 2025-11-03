package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter a number: 18
18 is a Niven number.
*/
public class A4Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = Math.abs(n);
        int sum = 0;
        int temp = original;
        while (temp != 0) {
            sum += temp % 10;
            temp /= 10;
        }
        if (sum != 0 && original % sum == 0)
            System.out.println(n + " is a Niven number.");
        else
            System.out.println(n + " is not a Niven number.");
        sc.close();
    }
}