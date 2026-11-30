package com.shravani.strings;

// Q7: Concatenate (join) one string to the end of another
public class ConcatStrings {
    public static void main(String[] args) {
        String str1 = "PHP Exercises and ";
        String str2 = "Python Exercises";
        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
        System.out.println("The concatenated string: " + str1.concat(str2));
    }
}
