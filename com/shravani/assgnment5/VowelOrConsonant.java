package com.shravani.assgnment5;

import java.util.Scanner;

// Q8: Vowel or consonant, with an error for invalid input
public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input an alphabet: ");
        String input = sc.next();

        if (input.length() > 1) {
            System.out.println("Error. Please enter only a single character");
        } else {
            char ch = input.charAt(0);
            if (!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))) {
                System.out.println("Error. Input is not a letter");
            } else {
                char lower = Character.toLowerCase(ch);
                if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                    System.out.println("Input letter is Vowel");
                } else {
                    System.out.println("Input letter is Consonant");
                }
            }
        }
        sc.close();
    }
}
