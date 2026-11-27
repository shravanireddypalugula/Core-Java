package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q3: Automorphic number - its square ends with the number itself (25 -> 625)
public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong();
        long square = n * n;
        if (String.valueOf(square).endsWith(String.valueOf(n))) {
            System.out.println(n + " is an Automorphic number (square = " + square + ")");
        } else {
            System.out.println(n + " is not an Automorphic number (square = " + square + ")");
        }
        sc.close();
    }
}
