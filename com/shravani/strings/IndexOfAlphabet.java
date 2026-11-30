package com.shravani.strings;

// Q19: Index of the FIRST occurrence of each letter of the alphabet
public class IndexOfAlphabet {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";
        System.out.println("Sample string of all alphabet: \"" + str + "\"");
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.print(c + "=" + str.indexOf(c) + "  ");
            if (c == 'j' || c == 't') System.out.println();
        }
        System.out.println();
    }
}
