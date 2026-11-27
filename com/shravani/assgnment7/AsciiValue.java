package com.shravani.assgnment7;

import java.util.Scanner;

// Basic Q10: Print the ASCII value of a character
public class AsciiValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        int ascii = ch;   // a char is stored as a number, so it converts directly
        System.out.println("ASCII value of " + ch + " is " + ascii);
        sc.close();
    }
}
