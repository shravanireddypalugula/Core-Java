package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q8: Sort an ArrayList
public class SortArrayList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow", "Black"));
        System.out.println("Before: " + colors);
        Collections.sort(colors);
        System.out.println("Sorted A-Z: " + colors);
        Collections.sort(colors, Collections.reverseOrder());
        System.out.println("Sorted Z-A: " + colors);
        
        ArrayList<Integer> numbers = new ArrayList<>(List.of(42, 7, 19, 3, 25));
        Collections.sort(numbers);
        System.out.println("Sorted numbers: " + numbers);
    }
}
