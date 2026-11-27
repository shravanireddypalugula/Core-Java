package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q36: Sum of natural numbers from 1 to n
public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Sum of natural numbers from 1 to " + n + " is " + sum);
        sc.close();
    }
}
