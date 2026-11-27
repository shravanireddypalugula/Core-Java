package com.shravani.assgnment7;

import java.util.Scanner;

// Number Q2: Convert a number to words (0 to 999,999,999)
public class NumberToWord {
    static String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen",
            "Eighteen", "Nineteen"};
    static String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    // Converts a number below 1000 into words
    static String belowThousand(int n) {
        String words = "";
        if (n >= 100) {
            words = ones[n / 100] + " Hundred ";
            n = n % 100;
        }
        if (n >= 20) {
            words = words + tens[n / 10] + " ";
            n = n % 10;
        }
        if (n > 0) {
            words = words + ones[n] + " ";
        }
        return words;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println("Zero");
        } else {
            String words = "";
            if (n >= 1000000) {
                words = words + belowThousand(n / 1000000) + "Million ";
                n = n % 1000000;
            }
            if (n >= 1000) {
                words = words + belowThousand(n / 1000) + "Thousand ";
                n = n % 1000;
            }
            words = words + belowThousand(n);
            System.out.println(words.trim());
        }
        sc.close();
    }
}
