package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q1: Reverse a number
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, reverse = 0;
        while (temp != 0) {
            reverse = reverse * 10 + temp % 10;
            temp = temp / 10;
        }
        System.out.println("Reverse of " + n + " is " + reverse);
        sc.close();
    }
}
