package com.assignment3;

import java.util.Scanner;
public class A3Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first side: ");
        double a = sc.nextDouble();
        System.out.print("Enter second side: ");
        double b = sc.nextDouble();
        System.out.print("Enter third side: ");
        double c = sc.nextDouble();
        if (a + b > c && b + c > a && c + a > b) {
            if (a == b && b == c)
                System.out.println("The triangle is Equilateral.");
            else if (a == b || b == c || a == c)
                System.out.println("The triangle is Isosceles.");
            else
                System.out.println("The triangle is Scalene.");
        } else {
            System.out.println("The given sides do not form a valid triangle.");
        }
        sc.close();
    }
}