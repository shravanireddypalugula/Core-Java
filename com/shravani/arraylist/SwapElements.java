package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q14: Swap two elements
public class SwapElements {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        System.out.println("Before: " + colors);
        Collections.swap(colors, 0, 2);   // swap index 0 and index 2
        System.out.println("After swapping index 0 and 2: " + colors);
    }
}
