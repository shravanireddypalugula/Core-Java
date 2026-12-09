package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q2: Iterate through all elements of an ArrayList
public class IterateArrayList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        
        System.out.println("Using a for-each loop:");
        for (String c : colors) {
            System.out.println("  " + c);
        }
        
        System.out.println("Using a normal for loop with get(i):");
        for (int i = 0; i < colors.size(); i++) {
            System.out.println("  " + colors.get(i));
        }
        
        System.out.println("Using forEach with a lambda:");
        colors.forEach(c -> System.out.println("  " + c));
    }
}
