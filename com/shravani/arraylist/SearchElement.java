package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q7: Search for an element
public class SearchElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        String[] searches = {"Blue", "Purple"};
        for (String s : searches) {
            if (colors.contains(s)) {
                System.out.println(s + " found at index " + colors.indexOf(s));
            } else {
                System.out.println(s + " not found");
            }
        }
    }
}
