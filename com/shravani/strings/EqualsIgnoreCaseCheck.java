package com.shravani.strings;

// Q14: Compare two strings, ignoring upper/lower case
public class EqualsIgnoreCaseCheck {
    public static void main(String[] args) {
        String a = "Stephen Edwin King";
        String b = "Walter Winchell";
        String c = "stephen edwin king";
        System.out.println("\"" + a + "\" equals \"" + b + "\"? " + a.equalsIgnoreCase(b));
        System.out.println("\"" + a + "\" equals \"" + c + "\"? " + a.equalsIgnoreCase(c));
    }
}
