package com.shravani.strings;

// Q4: Count the Unicode code points in a range of a String
public class CodePointCount {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        System.out.println("Original String : " + str);
        int count = str.codePointCount(1, 10);   // from index 1 up to (not including) 10
        System.out.println("Codepoint count = " + count);
    }
}
