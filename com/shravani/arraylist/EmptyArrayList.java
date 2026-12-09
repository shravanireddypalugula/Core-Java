package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q17: Empty an ArrayList
public class EmptyArrayList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + colors + " (size " + colors.size() + ")");
        colors.clear();    // removes every element
        System.out.println("After clear(): " + colors + " (size " + colors.size() + ")");
    }
}
