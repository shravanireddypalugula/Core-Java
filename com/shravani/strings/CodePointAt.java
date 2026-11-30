package com.shravani.strings;

// Q2: Get the Unicode code point at a given index
public class CodePointAt {
    public static void main(String[] args) {
        String str = "w3resource.com";
        System.out.println("Original String : " + str);
        System.out.println("Character(unicode point) = " + str.codePointAt(1));  // '3'
        System.out.println("Character(unicode point) = " + str.codePointAt(9));  // 'e'
    }
}
