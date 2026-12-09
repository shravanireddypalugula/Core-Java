package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q5: Update (replace) an element with a given element
public class UpdateElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        System.out.println("Before: " + colors);
        colors.set(1, "Black");    // set(index, newValue) replaces the old value
        System.out.println("After set(1, \"Black\"): " + colors);
    }
}
