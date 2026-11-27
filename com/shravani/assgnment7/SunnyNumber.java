package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q5: Sunny number - (number + 1) is a perfect square (8 -> 9)
public class SunnyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int root = (int) Math.sqrt(n + 1);
        if (root * root == n + 1) {
            System.out.println(n + " is a Sunny number");
        } else {
            System.out.println(n + " is not a Sunny number");
        }
        sc.close();
    }
}
