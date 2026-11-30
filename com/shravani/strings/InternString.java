package com.shravani.strings;

// Q20: Canonical representation of a string using intern()
public class InternString {
    public static void main(String[] args) {
        String str1 = "Java Exercises";
        String str2 = new StringBuffer("Java").append(" Exercises").toString();  // new object in heap
        String str3 = str2.intern();   // returns the copy from the String Pool

        System.out.println("str1 == str2? " + (str1 == str2));
        System.out.println("str1 == str3? " + (str1 == str3));
    }
}
