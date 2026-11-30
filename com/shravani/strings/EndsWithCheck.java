package com.shravani.strings;

// Q12: Check whether a string ends with another string
public class EndsWithCheck {
    public static void main(String[] args) {
        String str1 = "Python Exercises";
        String str2 = "Python Exercise";
        String end = "se";
        System.out.println("\"" + str1 + "\" ends with \"" + end + "\"? " + str1.endsWith(end));
        System.out.println("\"" + str2 + "\" ends with \"" + end + "\"? " + str2.endsWith(end));
    }
}
