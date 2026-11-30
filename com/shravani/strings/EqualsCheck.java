package com.shravani.strings;

// Q13: Check whether two String objects contain the same data
public class EqualsCheck {
    public static void main(String[] args) {
        String a = "Stephen Edwin King";
        String b = "Walter Winchell";
        String c = "Mike Royko";
        System.out.println("\"" + a + "\" equals \"" + b + "\"? " + a.equals(b));
        System.out.println("\"" + a + "\" equals \"" + c + "\"? " + a.equals(c));
    }
}
