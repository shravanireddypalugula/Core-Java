package com.shravani.assgnment5;

import java.util.Scanner;

// Q4: zero / positive / negative, plus "small" (< 1) or "large" (> 1,000,000)
public class ZeroPositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
        double n = sc.nextDouble();
        System.out.println("Input value: " + n);

        if (n == 0) {
            System.out.println("zero");
        } else {
            String size = "";
            if (Math.abs(n) < 1) {
                size = "Small ";
            } else if (Math.abs(n) > 1000000) {
                size = "Large ";
            }

            if (n > 0) {
                System.out.println(size + (size.isEmpty() ? "Positive" : "positive") + " number");
            } else {
                System.out.println(size + (size.isEmpty() ? "Negative" : "negative") + " number");
            }
        }
        sc.close();
    }
}
