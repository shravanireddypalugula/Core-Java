package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q22: Smith number - a non-prime whose digit sum equals the digit sum of its prime factors
// Example: 666 = 2 * 3 * 3 * 37 -> 6+6+6 = 18 and 2+3+3+3+7 = 18
public class SmithNumber {
    static int digitSum(int n) {
        int s = 0;
        while (n > 0) {
            s = s + n % 10;
            n = n / 10;
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, factorDigitSum = 0, factorCount = 0;
        for (int i = 2; i <= temp; i++) {
            while (temp % i == 0) {
                factorDigitSum = factorDigitSum + digitSum(i);
                factorCount++;
                temp = temp / i;
            }
        }
        // factorCount > 1 means the number is not prime
        if (factorCount > 1 && digitSum(n) == factorDigitSum) {
            System.out.println(n + " is a Smith number");
        } else {
            System.out.println(n + " is not a Smith number");
        }
        sc.close();
    }
}
