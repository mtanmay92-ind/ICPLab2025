package com.assignment3;

import java.util.Scanner;
public class A3Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of units consumed: ");
        double units = sc.nextDouble();
        double bill = 0;
        if (units <= 50)
            bill = units * 3.00;
        else if (units <= 200)
            bill = 50 * 3.00 + (units - 50) * 4.80;
        else if (units <= 400)
            bill = 50 * 3.00 + 150 * 4.80 + (units - 200) * 5.80;
        else
            bill = 50 * 3.00 + 150 * 4.80 + 200 * 5.80 + (units - 400) * 6.20;
        System.out.print("Do you want to pay your bill online? (Y/N): ");
        char ch = sc.next().charAt(0);
        double discount = 0;
        if (ch == 'Y' || ch == 'y') {
            discount = 0.03 * bill;
            System.out.printf("You received a 3%% online payment discount of Rs. %.2f%n", discount);
        }
        System.out.printf("Total Electricity Bill: Rs. %.2f%n", bill);
        System.out.printf("Amount Payable: Rs. %.2f%n", (bill - discount));
        sc.close();
    }
}