package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q6: Remove the third element
public class RemoveThirdElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("Before: " + colors);
        String removed = colors.remove(2);   // third element = index 2
        System.out.println("Removed: " + removed);
        System.out.println("After: " + colors);
    }
}
