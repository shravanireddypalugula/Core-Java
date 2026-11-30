package com.shravani.strings;

// Q46: Reverse every word in a string, using a method
public class ReverseEachWord {

    static String reverseWord(String word) {
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        return reversed;
    }

    public static void main(String[] args) {
        String str = "This is a test string";
        String[] words = str.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {
            result = result + reverseWord(words[i]);
            if (i < words.length - 1) result = result + " ";
        }
        System.out.println("The given string is: " + str);
        System.out.println("The string reversed word by word is:");
        System.out.println(result);
    }
}
