package com.shravani.assgnment4;

import java.util.Scanner;

// Q9: Sum, difference, product, average, distance, max and min of two integers
public class TwoIntegerOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input 1st integer: ");
        int a = sc.nextInt();
        System.out.print("Input 2nd integer: ");
        int b = sc.nextInt();

        System.out.println("Sum of two integers: " + (a + b));
        System.out.println("Difference of two integers: " + (a - b));
        System.out.println("Product of two integers: " + (a * b));
        System.out.printf("Average of two integers: %.2f%n", (a + b) / 2.0);
        System.out.println("Distance of two integers: " + Math.abs(a - b));
        System.out.println("Max integer: " + Math.max(a, b));
        System.out.println("Min integer: " + Math.min(a, b));
        sc.close();
    }
}
