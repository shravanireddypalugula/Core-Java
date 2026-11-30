package com.shravani.strings;

// Q27: Get a substring between two positions
public class SubstringBetween {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        System.out.println("old = " + str);
        System.out.println("new = " + str.substring(10, 25));   // from 10 up to (not including) 25
    }
}
