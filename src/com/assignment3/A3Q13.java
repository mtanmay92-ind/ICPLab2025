package com.assignment3;

import java.util.Scanner;
public class A3Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x coordinate: ");
        double x = sc.nextDouble();
        System.out.print("Enter y coordinate: ");
        double y = sc.nextDouble();
        if (x == 0 && y == 0)
            System.out.println("The point is at the origin.");
        else if (x == 0)
            System.out.println("(" + x + ", " + y + ") is on the Y-axis.");
        else if (y == 0)
            System.out.println("(" + x + ", " + y + ") is on the X-axis.");
        else if (x > 0 && y > 0)
            System.out.println("(" + x + ", " + y + ") is in quadrant I.");
        else if (x < 0 && y > 0)
            System.out.println("(" + x + ", " + y + ") is in quadrant II.");
        else if (x < 0 && y < 0)
            System.out.println("(" + x + ", " + y + ") is in quadrant III.");
        else
            System.out.println("(" + x + ", " + y + ") is in quadrant IV.");
        sc.close();
    }
}