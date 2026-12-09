package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q11: Reverse the elements
public class ReverseArrayList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        System.out.println("Before: " + colors);
        Collections.reverse(colors);
        System.out.println("Reversed: " + colors);
    }
}
