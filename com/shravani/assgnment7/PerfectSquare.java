package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q33: Check if a number is a perfect square (16 = 4 * 4)
public class PerfectSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int root = (int) Math.sqrt(n);
        if (n >= 0 && root * root == n) {
            System.out.println(n + " is a perfect square (" + root + " x " + root + ")");
        } else {
            System.out.println(n + " is not a perfect square");
        }
        sc.close();
    }
}
