package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q8: Keith number - start with its digits; keep adding the last k terms
// (k = number of digits). If the number appears in the series, it is a Keith number.
// Example: 14 -> 1, 4, 5, 9, 14
public class KeithNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        String s = String.valueOf(n);
        int k = s.length();
        int[] terms = new int[k];
        for (int i = 0; i < k; i++) {
            terms[i] = s.charAt(i) - '0';
        }
        int next = 0;
        while (next < n) {
            next = 0;
            for (int i = 0; i < k; i++) next = next + terms[i];
            for (int i = 0; i < k - 1; i++) terms[i] = terms[i + 1];   // shift left
            terms[k - 1] = next;
        }
        if (next == n && n > 9) {
            System.out.println(n + " is a Keith number");
        } else {
            System.out.println(n + " is not a Keith number");
        }
        sc.close();
    }
}
