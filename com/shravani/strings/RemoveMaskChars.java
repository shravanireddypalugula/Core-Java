package com.shravani.strings;

// Q41: Remove characters from a string that appear in another (mask) string
public class RemoveMaskChars {
    public static void main(String[] args) {
        String str = "the quick brown fox";
        String mask = "queen";
        String result = "";
        for (char c : str.toCharArray()) {
            if (mask.indexOf(c) == -1) {
                result = result + c;
            }
        }
        System.out.println("The given string is: " + str);
        System.out.println("The given mask string is: " + mask);
        System.out.println("The new string is: " + result);
    }
}
