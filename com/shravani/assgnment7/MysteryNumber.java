package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q21: Mystery number - can be written as a number plus its reverse (22 = 11 + 11, 121 = 29 + 92)
public class MysteryNumber {
    static int reverse(int n) {
        int r = 0;
        while (n > 0) {
            r = r * 10 + n % 10;
            n = n / 10;
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean found = false;
        for (int i = 1; i <= n / 2 && !found; i++) {
            if (i + reverse(i) == n) {
                System.out.println(n + " is a Mystery number (" + i + " + " + reverse(i) + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println(n + " is not a Mystery number");
        }
        sc.close();
    }
}
