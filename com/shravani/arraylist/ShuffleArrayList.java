package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q10: Shuffle the elements
public class ShuffleArrayList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + colors);
        Collections.shuffle(colors);    // random order each time you run it
        System.out.println("After shuffle: " + colors);
    }
}
