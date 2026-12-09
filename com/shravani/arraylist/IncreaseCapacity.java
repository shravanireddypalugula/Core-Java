package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q20: Increase the size (capacity) of an ArrayList
public class IncreaseCapacity {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(3);    // starts with room for 3
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        // ensureCapacity reserves room in advance, so adding many items later is faster
        colors.ensureCapacity(10);
        colors.add("Yellow");
        colors.add("White");
        System.out.println("After ensureCapacity(10) and adding 2 more: " + colors);
        System.out.println("Size: " + colors.size());
    }
}
