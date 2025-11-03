package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter first number: 4
Enter second number: 13
Enter third number: 3
4 7 10 13
The sum of number displayed is 34
*/
public class A4Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = sc.nextInt();
        System.out.print("Enter second number: ");
        int second = sc.nextInt();
        System.out.print("Enter third number: ");
        int step = sc.nextInt();
        int sum = 0;
        boolean firstPrinted = false;
        if (step == 0) {
            System.out.println("Step cannot be zero.");
            sc.close();
            return;
        }
        if ((step > 0 && first > second) || (step < 0 && first < second)) {
            System.out.println("No numbers to display with given step.");
            sc.close();
            return;
        }
        for (int i = first; (step > 0 ? i <= second : i >= second); i += step) {
            if (firstPrinted) System.out.print(" ");
            System.out.print(i);
            sum += i;
            firstPrinted = true;
        }
        System.out.println();
        System.out.println("The sum of number displayed is " + sum);
        sc.close();
    }
}