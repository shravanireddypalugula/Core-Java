package com.shravani.assgnment6;

import java.util.Scanner;

// Q15: Display the sum of n odd natural numbers
public class SumOfOddNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of terms is: ");
        int n = sc.nextInt();
        int sum = 0;
        System.out.println("The odd numbers are :");
        for (int i = 1; i <= n; i++) {
            int odd = 2 * i - 1;
            System.out.println(odd);
            sum = sum + odd;
        }
        System.out.println("The Sum of odd Natural Number upto " + n + " terms is: " + sum);
        sc.close();
    }
}
