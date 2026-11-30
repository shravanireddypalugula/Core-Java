package com.shravani.strings;

// Q39: First non-repeating character in a string
public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String str = "gibblegabbler";
        int[] count = new int[256];
        for (char c : str.toCharArray()) count[c]++;

        System.out.println("The given string is: " + str);
        for (char c : str.toCharArray()) {
            if (count[c] == 1) {
                System.out.println("The first non repeated character in String is: " + c);
                return;
            }
        }
        System.out.println("Every character repeats");
    }
}
