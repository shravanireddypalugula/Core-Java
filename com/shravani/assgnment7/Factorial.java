package com.shravani.assgnment7;

import java.util.Scanner;

// Basic Q4: Factorial of a number (n! = n * (n-1) * ... * 1)
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long factorial = 1;
        for (int i = n; i >= 1; i--) {
            factorial = factorial * i;
        }
        System.out.println(n + "! = " + factorial);
        sc.close();
    }
}
