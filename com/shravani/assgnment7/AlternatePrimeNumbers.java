package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q26: Display alternate prime numbers up to a limit (2, 5, 11, 17, ...)
public class AlternatePrimeNumbers {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the limit: ");
        int limit = sc.nextInt();
        int count = 0;
        System.out.print("Alternate prime numbers up to " + limit + ": ");
        for (int i = 2; i <= limit; i++) {
            if (isPrime(i)) {
                if (count % 2 == 0) {
                    System.out.print(i + " ");
                }
                count++;
            }
        }
        System.out.println();
        sc.close();
    }
}
