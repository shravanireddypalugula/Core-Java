package com.shravani.assgnment5;

import java.util.Scanner;

// Switch Q3: Check whether a character is a vowel or consonant
public class VowelConsonantSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a character: ");
        char ch = sc.next().charAt(0);

        if (!Character.isLetter(ch)) {
            System.out.println("Error. Input is not a letter");
        } else {
            switch (Character.toLowerCase(ch)) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    System.out.println(ch + " is a Vowel");
                    break;
                default:
                    System.out.println(ch + " is a Consonant");
            }
        }
        sc.close();
    }
}
