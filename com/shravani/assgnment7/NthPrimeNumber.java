package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q25: Find the nth prime number (5th prime is 11)
public class NthPrimeNumber {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int count = 0, number = 1;
        while (count < n) {
            number++;
            if (isPrime(number)) count++;
        }
        System.out.println("Prime number #" + n + " is " + number);
        sc.close();
    }
}
