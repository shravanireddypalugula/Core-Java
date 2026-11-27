package com.shravani.assgnment6;

import java.util.Scanner;

// Q23 (second one): Inverted star triangle that shifts right
public class InvertedStarTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the number: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int s = 1; s <= i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
