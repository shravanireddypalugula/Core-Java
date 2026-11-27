package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q27: Square root without Math.sqrt (Newton's method - keep improving a guess)
public class SquareRootWithoutSqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = sc.nextDouble();
        if (n < 0) {
            System.out.println("Square root of a negative number is not real");
        } else if (n == 0) {
            System.out.println("Square root of 0 is 0");
        } else {
            double guess = n / 2;
            for (int i = 0; i < 20; i++) {
                guess = (guess + n / guess) / 2;
            }
            System.out.printf("Square root of %.2f is %.4f%n", n, guess);
        }
        sc.close();
    }
}
