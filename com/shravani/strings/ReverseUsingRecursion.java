package com.shravani.strings;

// Q44: Reverse a string using recursion
public class ReverseUsingRecursion {

    static String reverse(String s) {
        if (s.isEmpty()) return s;                       // base case: nothing left
        return reverse(s.substring(1)) + s.charAt(0);    // reverse the rest, then add the first char at the end
    }

    public static void main(String[] args) {
        String str = "The quick brown fox jumps";
        System.out.println("The given string is: " + str);
        System.out.println("The string in reverse order is:");
        System.out.println(reverse(str));
    }
}
