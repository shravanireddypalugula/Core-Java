package com.shravani.strings;

// Q10: Compare a string to a StringBuffer using contentEquals()
public class ContentEqualsStringBuffer {
    public static void main(String[] args) {
        String str1 = "example.com";
        String str2 = "Example.com";
        StringBuffer sb = new StringBuffer("example.com");
        System.out.println("Comparing " + str1 + " and " + sb + ": " + str1.contentEquals(sb));
        System.out.println("Comparing " + str2 + " and " + sb + ": " + str2.contentEquals(sb));
    }
}
