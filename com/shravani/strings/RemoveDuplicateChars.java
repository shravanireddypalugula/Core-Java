package com.shravani.strings;

// Q38: Remove duplicate characters from a string (keep the first occurrence)
public class RemoveDuplicateChars {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (result.indexOf(c) == -1) {
                result = result + c;
            }
        }
        System.out.println("The given string is: " + str);
        System.out.println("After removing duplicates characters the new string is: " + result);
    }
}
