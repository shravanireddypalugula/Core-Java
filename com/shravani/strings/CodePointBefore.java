package com.shravani.strings;

// Q3: Get the Unicode code point BEFORE a given index
public class CodePointBefore {
    public static void main(String[] args) {
        String str = "w3resource.com";
        System.out.println("Original String : " + str);
        System.out.println("Character(unicode point) = " + str.codePointBefore(1));  // 'w'
        System.out.println("Character(unicode point) = " + str.codePointBefore(9));  // 'c'
    }
}
