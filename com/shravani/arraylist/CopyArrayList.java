package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q9: Copy one ArrayList into another
public class CopyArrayList {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>(List.of("Red", "Green", "Blue"));
        ArrayList<String> list2 = new ArrayList<>(List.of("One", "Two", "Three"));
        System.out.println("list1: " + list1);
        System.out.println("list2 before: " + list2);
        // Collections.copy overwrites list2's elements with list1's (list2 must be at least as big)
        Collections.copy(list2, list1);
        System.out.println("list2 after Collections.copy: " + list2);
        
        // The simplest copy: pass the old list to the constructor
        ArrayList<String> list3 = new ArrayList<>(list1);
        System.out.println("list3 (new ArrayList<>(list1)): " + list3);
    }
}
