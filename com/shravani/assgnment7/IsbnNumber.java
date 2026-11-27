package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q18: ISBN-10 check - (1*d1 + 2*d2 + ... + 10*d10) must be divisible by 11
// Example: 1259060977
public class IsbnNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 10-digit ISBN: ");
        String isbn = sc.next();
        if (isbn.length() != 10) {
            System.out.println("Invalid input. ISBN must have 10 digits");
        } else {
            int sum = 0;
            for (int i = 0; i < 10; i++) {
                sum = sum + (i + 1) * (isbn.charAt(i) - '0');
            }
            if (sum % 11 == 0) {
                System.out.println(isbn + " is a valid ISBN");
            } else {
                System.out.println(isbn + " is not a valid ISBN");
            }
        }
        sc.close();
    }
}
