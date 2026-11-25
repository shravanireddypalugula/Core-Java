package com.shravani.assgnment4;

import java.util.Scanner;

// Q8: Square, cube and fourth power of a number
public class PowersOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
        double n = sc.nextDouble();
        System.out.printf("Square: %.2f%n", Math.pow(n, 2));
        System.out.printf("Cube: %.2f%n", Math.pow(n, 3));
        System.out.printf("Fourth power: %.2f%n", Math.pow(n, 4));
        sc.close();
    }
}
