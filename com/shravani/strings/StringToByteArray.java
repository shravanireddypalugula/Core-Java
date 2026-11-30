package com.shravani.strings;

// Q16: Get the contents of a string as a byte array
public class StringToByteArray {
    public static void main(String[] args) {
        String str = "This is a sample String.";
        byte[] bytes = str.getBytes();            // each character becomes a number
        System.out.println("First 4 bytes: " + bytes[0] + " " + bytes[1] + " " + bytes[2] + " " + bytes[3]);
        String newStr = new String(bytes);         // turn the bytes back into a String
        System.out.println("The new String equals " + newStr);
    }
}
