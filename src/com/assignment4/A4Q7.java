package com.assignment4;

import java.util.Scanner;
/*
Sample run for number 5 (formatted):
Using for loop (1 to 3):
5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
Using while loop (4 to 6):
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
Using do-while loop (7 to 10):
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
*/
public class A4Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("\nUsing for loop (1 to 3):");
        for (int i = 1; i <= 3; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        System.out.println("\nUsing while loop (4 to 6):");
        int i = 4;
        while (i <= 6) {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        }
        System.out.println("\nUsing do-while loop (7 to 10):");
        i = 7;
        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);
        sc.close();
    }
}