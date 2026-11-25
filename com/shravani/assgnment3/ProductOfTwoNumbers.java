package com.shravani.assgnment3;

import java.util.Scanner;

// Q5: Take two numbers as input and display their product
public class ProductOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input first number: ");
        int a = sc.nextInt();
        System.out.print("Input second number: ");
        int b = sc.nextInt();
        System.out.println(a + " x " + b + " = " + (a * b));
        sc.close();
    }
}
