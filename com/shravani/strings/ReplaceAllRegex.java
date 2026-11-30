package com.shravani.strings;

// Q25: Replace every match of a regular expression
public class ReplaceAllRegex {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        System.out.println("Original string: " + str);
        System.out.println("New String: " + str.replaceAll("fox", "cat"));
    }
}
