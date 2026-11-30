package com.shravani.strings;

import java.util.Arrays;

// Q17: Get the contents of a string as a character array
public class StringToCharArray {
    public static void main(String[] args) {
        String str = "Java Exercises";
        char[] arr = str.toCharArray();
        // Printing the array object itself shows its memory reference, like [C@2a139a55
        System.out.println("The char array equals \"" + arr.toString() + "\"");
        // To see the actual characters:
        System.out.println("The characters are " + Arrays.toString(arr));
    }
}
