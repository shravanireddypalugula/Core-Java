package com.shravani.strings;

// Q35: All permutations of a string WITH repetition (PQR -> PPP, PPQ, ... RRR)
public class PermutationsWithRepetition {

    static void permute(String chars, String current) {
        if (current.length() == chars.length()) {
            System.out.println(current);
            return;
        }
        for (int i = 0; i < chars.length(); i++) {
            permute(chars, current + chars.charAt(i));
        }
    }

    public static void main(String[] args) {
        String str = "PQR";
        System.out.println("The given string is: " + str);
        System.out.println("The permuted strings are:");
        permute(str, "");
    }
}
