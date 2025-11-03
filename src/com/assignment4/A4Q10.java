package com.assignment4;

import java.util.Scanner;
/*
Sample run:
Enter an integer number: 10203040
After removing 0 from number 10203040, the new number is 1234.
*/
public class A4Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        String s = sc.next();
        boolean negative = s.startsWith("-");
        if (negative) s = s.substring(1);
        String removed = s.replace("0", "");
        if (removed.isEmpty()) removed = "0";
        if (negative) removed = "-" + removed;
        System.out.println("After removing 0 from number " + (negative ? "-" : "") + s + ", the new number is");
        System.out.println(removed + ".");
        sc.close();
    }
}