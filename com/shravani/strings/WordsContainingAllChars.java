package com.shravani.strings;

// Q42: Print the strings that contain all the letters of a given word
public class WordsContainingAllChars {

    static boolean containsAll(String text, String word) {
        int[] available = new int[256];
        for (char c : text.toCharArray()) available[c]++;
        for (char c : word.toCharArray()) {
            if (available[c] == 0) return false;
            available[c]--;   // each letter can be used once, so "bib" needs two b's
        }
        return true;
    }

    public static void main(String[] args) {
        String[] list = {"rabbit", "bribe", "dog"};
        String word = "bib";
        System.out.println("The given strings are: rabbit  bribe  dog");
        System.out.println("The given word is: " + word);
        System.out.println("The strings containing all the letters of the given word are:");
        for (String s : list) {
            if (containsAll(s, word)) System.out.println(s);
        }
    }
}
