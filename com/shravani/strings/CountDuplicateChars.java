package com.shravani.strings;

// Q50: Count and print all the duplicate characters in a string
public class CountDuplicateChars {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        int[] count = new int[256];
        for (char c : str.toCharArray()) count[c]++;

        System.out.println("The given string is: " + str);
        System.out.println("The duplicate characters and counts are:");
        for (char c : str.toCharArray()) {
            if (count[c] > 1) {
                System.out.println(c + " appears " + count[c] + " times");
                count[c] = 0;   // so each character is printed only once
            }
        }
    }
}
