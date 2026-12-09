package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q21: Replace the second element with a given element
public class ReplaceSecondElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        System.out.println("Before: " + colors);
        String old = colors.set(1, "White");   // second element = index 1; set returns the old value
        System.out.println("Replaced " + old + " with White");
        System.out.println("After: " + colors);
    }
}
