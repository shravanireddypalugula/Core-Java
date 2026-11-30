package com.shravani.strings;

// Q45: Reverse the order of words in a string
public class ReverseWords {
    public static void main(String[] args) {
        String str = "Reverse words in a given string";
        String[] words = str.split(" ");
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result = result + words[i];
            if (i > 0) result = result + " ";
        }
        System.out.println("The given string is: " + str);
        System.out.println("The new string after reversed the words: " + result);
    }
}
