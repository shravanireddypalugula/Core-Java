package com.shravani.strings;

// Q32: Longest palindromic substring (expand around each center)
public class LongestPalindromicSubstring {

    // Expands outward while the characters on both sides match, returns the palindrome found
    static String expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return s.substring(left + 1, right);
    }

    public static void main(String[] args) {
        String str = "thequickbrownfoxxofnworbquickthe";
        String longest = "";
        for (int i = 0; i < str.length(); i++) {
            String odd = expand(str, i, i);        // center on one character, like "aba"
            String even = expand(str, i, i + 1);   // center between two characters, like "abba"
            if (odd.length() > longest.length()) longest = odd;
            if (even.length() > longest.length()) longest = even;
        }
        System.out.println("The given string is: " + str);
        System.out.println("The longest palindrome substring in the given string is: " + longest);
        System.out.println("The length of the palindromic substring is: " + longest.length());
    }
}
