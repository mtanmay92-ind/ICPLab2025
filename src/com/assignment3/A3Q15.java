package com.assignment3;

import java.util.Scanner;
public class A3Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("scissor (0), rock (1), paper (2): ");
        int user = sc.nextInt();
        int comp = (int)(Math.random() * 3);
        String[] names = {"scissor", "rock", "paper"};
        System.out.println("The computer is " + names[comp] + ". You are " + names[user] + ".");
        if (user == comp)
            System.out.println("It is a draw");
        else if ((user == 0 && comp == 2) || (user == 1 && comp == 0) || (user == 2 && comp == 1))
            System.out.println("You won");
        else
            System.out.println("You lose");
        sc.close();
    }
}