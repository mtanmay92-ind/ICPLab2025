package com.assignment4;

/*
Sample run:
Sum of squares of first 100 natural numbers = 338350
Square of the sum of first 100 natural numbers = 25502500
Difference = 25164150
*/
public class A4Q15 {
    public static void main(String[] args) {
        int n = 100;
        long sumSquares = 0;
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sumSquares += (long)i * i;
            sum += i;
        }
        long squareOfSum = sum * sum;
        System.out.println("Sum of squares of first " + n + " natural numbers = " + sumSquares);
        System.out.println("Square of the sum of first " + n + " natural numbers = " + squareOfSum);
        System.out.println("Difference = " + (squareOfSum - sumSquares));
    }
}