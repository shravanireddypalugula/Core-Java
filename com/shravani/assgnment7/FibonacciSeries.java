package com.shravani.assgnment7;

import java.util.Scanner;

// Basic Q1: Fibonacci series - each number is the sum of the previous two
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many terms? ");
        int n = sc.nextInt();
        int first = 0, second = 1;
        System.out.print("Fibonacci series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
        sc.close();
    }
}
