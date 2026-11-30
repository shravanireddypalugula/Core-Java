package com.shravani.strings;

// Q31: Remove spaces at the start and end of a string
public class TrimDemo {
    public static void main(String[] args) {
        String str = "   Java Exercises   ";
        System.out.println("Original String: [" + str + "]");
        System.out.println("New String: [" + str.trim() + "]");
    }
}
