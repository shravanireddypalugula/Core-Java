package com.shravani.assgnment4;

import java.util.Scanner;

// Q10: Break an integer into a sequence of digits
public class BreakIntoDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input six non-negative digits: ");
        int number = sc.nextInt();

        int d1 = number / 100000 % 10;
        int d2 = number / 10000 % 10;
        int d3 = number / 1000 % 10;
        int d4 = number / 100 % 10;
        int d5 = number / 10 % 10;
        int d6 = number % 10;

        System.out.println(d1 + " " + d2 + " " + d3 + " " + d4 + " " + d5 + " " + d6);
        sc.close();
    }
}
