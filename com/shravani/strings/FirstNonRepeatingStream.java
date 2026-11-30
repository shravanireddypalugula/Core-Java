package com.shravani.strings;

import java.util.ArrayList;

// Q49: First non-repeating character while reading a stream of characters one by one
public class FirstNonRepeatingStream {
    public static void main(String[] args) {
        String stream = "godisgood";
        int[] count = new int[256];
        ArrayList<Character> nonRepeating = new ArrayList<>();   // in the order they arrived

        System.out.println("String: " + stream);
        for (char c : stream.toCharArray()) {
            System.out.println("Reading: " + c);
            count[c]++;
            if (count[c] == 1) {
                nonRepeating.add(c);
            } else {
                nonRepeating.remove(Character.valueOf(c));
            }
            if (nonRepeating.isEmpty()) {
                System.out.println("The first non-repeating character so far is: none");
            } else {
                System.out.println("The first non-repeating character so far is: " + nonRepeating.get(0));
            }
        }
    }
}
