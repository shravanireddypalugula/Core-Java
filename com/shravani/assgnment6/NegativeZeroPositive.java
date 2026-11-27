package com.shravani.assgnment6;

import java.util.Scanner;

// Q27: Check whether a number is negative, zero, or positive
public class NegativeZeroPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println("Number is positive");
        } else if (n < 0) {
            System.out.println("Number is negative");
        } else {
            System.out.println("Number is zero");
        }
        sc.close();
    }
}
