package com.shravani.assgnment5;

import java.util.Scanner;

// Q3: Print the greatest of three numbers
public class GreatestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the 1st number: ");
        int a = sc.nextInt();
        System.out.print("Input the 2nd number: ");
        int b = sc.nextInt();
        System.out.print("Input the 3rd number: ");
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("The greatest: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("The greatest: " + b);
        } else {
            System.out.println("The greatest: " + c);
        }
        sc.close();
    }
}
