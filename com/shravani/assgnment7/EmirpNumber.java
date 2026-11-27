package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q13: Emirp number - a prime whose reverse is a different prime (13 -> 31)
public class EmirpNumber {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, reverse = 0;
        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp = temp / 10;
        }
        if (isPrime(n) && isPrime(reverse) && n != reverse) {
            System.out.println(n + " is an Emirp number (reverse " + reverse + " is also prime)");
        } else {
            System.out.println(n + " is not an Emirp number");
        }
        sc.close();
    }
}
