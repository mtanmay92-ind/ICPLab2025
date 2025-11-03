package com.assignment4;

import java.util.Scanner;
/*
Sample run (N=4):
1
121
1213121
121312141213121
*/
public class A4Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int N = sc.nextInt();
        String line = "1";
        if (N >= 1) System.out.println(line);
        for (int i = 2; i <= N; i++) {
            line = line + i + line;
            System.out.println(line);
        }
        sc.close();
    }
}