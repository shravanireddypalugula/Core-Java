package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q3: Insert an element at the first position
public class InsertAtFirst {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + colors);
        colors.add(0, "Pink");     // add(index, element) shifts the others to the right
        System.out.println("After inserting Pink at index 0: " + colors);
    }
}
