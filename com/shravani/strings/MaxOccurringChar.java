package com.shravani.strings;

// Q43: Character that occurs the most in a string
public class MaxOccurringChar {
    public static void main(String[] args) {
        String str = "test string";
        int[] count = new int[256];
        for (char c : str.toCharArray()) {
            if (c != ' ') count[c]++;
        }
        char maxChar = ' ';
        int max = 0;
        for (char c : str.toCharArray()) {
            if (count[c] > max) {
                max = count[c];
                maxChar = c;
            }
        }
        System.out.println("The given string is: " + str);
        System.out.println("Max occurring character in the given string is: " + maxChar);
    }
}
