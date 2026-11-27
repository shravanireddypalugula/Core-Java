package com.shravani.assgnment7;

import java.util.Scanner;

// Basic Q5: Armstrong number - sum of each digit raised to the number of digits equals the number
// Example: 153 = 1^3 + 5^3 + 3^3
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int digits = String.valueOf(n).length();
        int temp = n, sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + (int) Math.pow(digit, digits);
            temp = temp / 10;
        }
        if (sum == n) {
            System.out.println(n + " is an Armstrong number");
        } else {
            System.out.println(n + " is not an Armstrong number");
        }
        sc.close();
    }
}
