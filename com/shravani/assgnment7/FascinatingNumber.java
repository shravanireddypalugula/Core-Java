package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q7: Fascinating number - joining n, 2n and 3n gives all digits 1-9 exactly once
// Example: 192 -> "192" + "384" + "576" = 192384576
public class FascinatingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (3 digits or more): ");
        int n = sc.nextInt();
        String joined = "" + n + (2 * n) + (3 * n);
        boolean fascinating = n >= 100 && joined.length() == 9;
        for (char d = '1'; d <= '9' && fascinating; d++) {
            if (joined.indexOf(d) == -1) {
                fascinating = false;
            }
        }
        System.out.println("Joined value: " + joined);
        if (fascinating) {
            System.out.println(n + " is a Fascinating number");
        } else {
            System.out.println(n + " is not a Fascinating number");
        }
        sc.close();
    }
}
