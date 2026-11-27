package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q23: Strontio number - a 4-digit number where 2 x number has the same
// tens and hundreds digits (1386 x 2 = 2772 -> middle digits 7 and 7)
public class StrontioNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 4-digit number: ");
        int n = sc.nextInt();
        int doubled = n * 2;
        int tens = (doubled / 10) % 10;
        int hundreds = (doubled / 100) % 10;
        if (n >= 1000 && n <= 9999 && tens == hundreds) {
            System.out.println(n + " is a Strontio number (" + n + " x 2 = " + doubled + ")");
        } else {
            System.out.println(n + " is not a Strontio number");
        }
        sc.close();
    }
}
