package com.shravani.strings;

// Q11: Create a new String from a character array
public class StringFromCharArray {
    public static void main(String[] args) {
        char[] arr = {'2', '3', '4'};
        String pages = new String(arr);        // or String.valueOf(arr)
        System.out.println("The book contains " + pages + " pages.");
    }
}
