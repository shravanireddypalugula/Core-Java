package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q32: Check if a number is positive or negative
public class PositiveOrNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println(n + " is positive");
        } else if (n < 0) {
            System.out.println(n + " is negative");
        } else {
            System.out.println("The number is zero");
        }
        sc.close();
    }
}
