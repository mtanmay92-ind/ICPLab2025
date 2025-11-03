package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter a number (0 to stop): 5
5 is an odd number.
Enter a number (0 to stop): 12
12 is an even number.
Enter a number (0 to stop): 0
Program terminated.
*/
public class A4Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        do {
            System.out.print("Enter a number (0 to stop): ");
            num = sc.nextInt();
            if (num == 0) {
                System.out.println("Program terminated.");
                break;
            }
            if (num % 2 == 0)
                System.out.println(num + " is an even number.");
            else
                System.out.println(num + " is an odd number.");
        } while (num != 0);
        sc.close();
    }
}