package com.shravani.exceptions;

// Q7: A method that takes a string and throws an exception if it has no vowels
public class VowelCheck {

    static class NoVowelException extends Exception {
        NoVowelException(String message) {
            super(message);
        }
    }

    static void checkVowels(String text) throws NoVowelException {
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("\"" + text + "\" contains vowels");
                return;   // found one - no need to keep checking
            }
        }
        throw new NoVowelException("\"" + text + "\" does not contain any vowels");
    }

    public static void main(String[] args) {
        String[] words = {"Java", "rhythm", "Programming", "TV", "sky"};
        for (String w : words) {
            try {
                checkVowels(w);
            } catch (NoVowelException e) {
                System.out.println("Exception: " + e.getMessage());
            }
        }
    }
}
