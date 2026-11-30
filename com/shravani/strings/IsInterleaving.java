package com.shravani.strings;

// Q36: Check whether a string is an interleaving of two other strings (unique characters)
public class IsInterleaving {

    static boolean check(String result, String a, String b) {
        if (result.length() != a.length() + b.length()) return false;
        int i = 0, j = 0;
        for (int k = 0; k < result.length(); k++) {
            char c = result.charAt(k);
            if (i < a.length() && a.charAt(i) == c) {
                i++;
            } else if (j < b.length() && b.charAt(j) == c) {
                j++;
            } else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String a = "MNO", b = "PQ";
        String[] tests = {"PMQNO", "PNQMO"};
        for (String t : tests) {
            System.out.println("The given string is: " + t);
            System.out.println("The interleaving strings are " + a + " and " + b);
            System.out.println("The given string is interleaving: " + check(t, a, b));
            System.out.println();
        }
    }
}
