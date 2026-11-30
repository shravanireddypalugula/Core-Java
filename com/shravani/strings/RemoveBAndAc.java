package com.shravani.strings;

// Q48: Remove every "b" and every "ac" from a string
public class RemoveBAndAc {
    public static void main(String[] args) {
        String str = "abrambabasc";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'b') continue;   // skip every b
            // skip "ac": if the last kept character is 'a' and this one is 'c', remove both
            if (c == 'c' && result.length() > 0 && result.charAt(result.length() - 1) == 'a') {
                result.deleteCharAt(result.length() - 1);
                continue;
            }
            result.append(c);
        }
        System.out.println("The given string is: " + str);
        System.out.println("After removing the new string is: " + result);
    }
}
