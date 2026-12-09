package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q12: Extract a portion of an ArrayList
public class ExtractPortion {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow", "White", "Black"));
        System.out.println("Full list: " + colors);
        // subList(from, to): from index 1 up to (not including) index 4
        List<String> portion = colors.subList(1, 4);
        System.out.println("subList(1, 4): " + portion);
    }
}
