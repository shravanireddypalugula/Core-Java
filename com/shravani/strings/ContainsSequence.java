package com.shravani.strings;

// Q8: Test whether a string contains a given sequence of characters
public class ContainsSequence {
    public static void main(String[] args) {
        String str = "PHP Exercises and Python Exercises";
        String seq = "and";
        System.out.println("Original String: " + str);
        System.out.println("Specified sequence of char values: " + seq);
        System.out.println(str.contains(seq));
    }
}
