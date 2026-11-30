package com.shravani.strings;

// Q28: Copy the characters of a string into a char array using getChars()
public class GetCharsToArray {
    public static void main(String[] args) {
        String str = "Java Exercises.";
        char[] arr = new char[str.length()];
        str.getChars(0, str.length(), arr, 0);   // (from, to, destination, destination start)
        System.out.println(arr);                 // println prints a char array as text
    }
}
