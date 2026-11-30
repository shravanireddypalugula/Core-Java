package com.shravani.strings;

// Q37: Longest substring without repeating characters
public class LongestUniqueSubstring {
    public static void main(String[] args) {
        String str = "pickoutthelongestsubstring";
        String longest = "";
        for (int start = 0; start < str.length(); start++) {
            String current = "";
            for (int end = start; end < str.length(); end++) {
                char c = str.charAt(end);
                if (current.indexOf(c) != -1) break;   // repeated character - stop
                current = current + c;
            }
            if (current.length() > longest.length()) longest = current;
        }
        System.out.println("Input String : " + str);
        System.out.println("The longest substring : " + longest);
        System.out.println("The longest Substring Length : " + longest.length());
    }
}
