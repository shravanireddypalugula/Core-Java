package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q16: Clone an ArrayList to another ArrayList
public class CloneArrayList {
    public static void main(String[] args) {
        ArrayList<String> original = new ArrayList<>(List.of("Red", "Green", "Blue"));
        @SuppressWarnings("unchecked")
        ArrayList<String> copy = (ArrayList<String>) original.clone();
        System.out.println("Original: " + original);
        System.out.println("Clone: " + copy);
        
        copy.add("White");      // changing the clone does not change the original
        System.out.println("After adding White to the clone:");
        System.out.println("Original: " + original);
        System.out.println("Clone: " + copy);
    }
}
