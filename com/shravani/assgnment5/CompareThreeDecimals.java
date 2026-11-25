package com.shravani.assgnment5;

import java.util.Scanner;

// Q6: Check whether two floating-point numbers are the same up to three decimal places
public class CompareThreeDecimals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input floating-point number: ");
        double a = sc.nextDouble();
        System.out.print("Input floating-point another number: ");
        double b = sc.nextDouble();

        // Multiply by 1000 and round, so 25.586 becomes 25586
        long first = Math.round(a * 1000);
        long second = Math.round(b * 1000);

        if (first == second) {
            System.out.println("They are the same up to three decimal places");
        } else {
            System.out.println("They are different");
        }
        sc.close();
    }
}
