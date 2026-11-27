package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q29: GCD (greatest common divisor) of two numbers using the Euclidean method
public class GcdOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int x = a, y = b;
        while (y != 0) {
            int remainder = x % y;
            x = y;
            y = remainder;
        }
        System.out.println("GCD of " + a + " and " + b + " is " + x);
        sc.close();
    }
}
