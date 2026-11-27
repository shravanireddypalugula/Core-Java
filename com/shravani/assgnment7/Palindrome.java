package com.shravani.assgnment7;

import java.util.Scanner;

// Basic Q3: Palindrome check for a number and for a string
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n, reverse = 0;
        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp = temp / 10;
        }
        if (n == reverse) {
            System.out.println(n + " is a palindrome number");
        } else {
            System.out.println(n + " is not a palindrome number");
        }

        System.out.print("Enter a word: ");
        String word = sc.next();
        String reversedWord = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversedWord = reversedWord + word.charAt(i);
        }
        if (word.equalsIgnoreCase(reversedWord)) {
            System.out.println(word + " is a palindrome string");
        } else {
            System.out.println(word + " is not a palindrome string");
        }
        sc.close();
    }
}
