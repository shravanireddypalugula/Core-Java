package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q6: Tech number - even number of digits; split into two halves,
// and (first half + second half)^2 equals the number (2025 -> (20 + 25)^2 = 2025)
public class TechNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int digits = String.valueOf(n).length();
        if (digits % 2 != 0) {
            System.out.println(n + " is not a Tech number (odd number of digits)");
        } else {
            int divisor = (int) Math.pow(10, digits / 2);
            int firstHalf = n / divisor;
            int secondHalf = n % divisor;
            int sum = firstHalf + secondHalf;
            if (sum * sum == n) {
                System.out.println(n + " is a Tech number");
            } else {
                System.out.println(n + " is not a Tech number");
            }
        }
        sc.close();
    }
}
