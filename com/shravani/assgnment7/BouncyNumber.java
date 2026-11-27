package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q20: Bouncy number - digits are neither all increasing nor all decreasing (155349)
public class BouncyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.next();
        boolean increasing = true, decreasing = true;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) > s.charAt(i + 1)) increasing = false;
            if (s.charAt(i) < s.charAt(i + 1)) decreasing = false;
        }
        if (!increasing && !decreasing) {
            System.out.println(s + " is a Bouncy number");
        } else {
            System.out.println(s + " is not a Bouncy number");
        }
        sc.close();
    }
}
