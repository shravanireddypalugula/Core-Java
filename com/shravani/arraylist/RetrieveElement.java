package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q4: Retrieve an element at a given index
public class RetrieveElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        System.out.println("List: " + colors);
        System.out.println("Element at index 0: " + colors.get(0));
        System.out.println("Element at index 2: " + colors.get(2));
    }
}
