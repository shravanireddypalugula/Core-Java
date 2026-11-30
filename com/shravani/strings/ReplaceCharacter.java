package com.shravani.strings;

// Q24: Replace a character with another character
public class ReplaceCharacter {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        System.out.println("Original string: " + str);
        System.out.println("New String: " + str.replace('d', 'f'));
    }
}
