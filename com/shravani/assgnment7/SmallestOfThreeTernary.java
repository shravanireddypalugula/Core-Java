package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q31: Smallest of three numbers using the ternary operator ( ? : )
public class SmallestOfThreeTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int smallest = (a < b) ? ((a < c) ? a : c) : ((b < c) ? b : c);
        System.out.println("Smallest number is " + smallest);
        sc.close();
    }
}
