package com.shravani.strings;

// Q26: Check whether a string starts with another string
public class StartsWithCheck {
    public static void main(String[] args) {
        String str1 = "Red is favorite color.";
        String str2 = "Orange is also my favorite color.";
        System.out.println(str1 + " starts with Red? " + str1.startsWith("Red"));
        System.out.println(str2 + " starts with Red? " + str2.startsWith("Red"));
    }
}
