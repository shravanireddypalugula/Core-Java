package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q9: Neon number - sum of the digits of its square equals the number (9 -> 81 -> 8 + 1 = 9)
public class NeonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int square = n * n, sum = 0;
        while (square > 0) {
            sum = sum + square % 10;
            square = square / 10;
        }
        if (sum == n) {
            System.out.println(n + " is a Neon number");
        } else {
            System.out.println(n + " is not a Neon number");
        }
        sc.close();
    }
}
