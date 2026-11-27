package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q24: Xylem / Phloem number
// Xylem: sum of the first and last digits equals the sum of the middle digits (825122: 8+2 = 2+5+1+2)
// Phloem: those two sums are different
public class XylemPhloemNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.next();
        int extremeSum = (s.charAt(0) - '0') + (s.charAt(s.length() - 1) - '0');
        int meanSum = 0;
        for (int i = 1; i < s.length() - 1; i++) {
            meanSum = meanSum + (s.charAt(i) - '0');
        }
        System.out.println("Extreme digits sum: " + extremeSum + ", Middle digits sum: " + meanSum);
        if (extremeSum == meanSum) {
            System.out.println(s + " is a Xylem number");
        } else {
            System.out.println(s + " is a Phloem number");
        }
        sc.close();
    }
}
