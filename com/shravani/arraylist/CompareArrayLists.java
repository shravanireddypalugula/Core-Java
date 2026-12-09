package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q13: Compare two ArrayLists
public class CompareArrayLists {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>(List.of("Red", "Green", "Blue"));
        ArrayList<String> list2 = new ArrayList<>(List.of("Red", "Green", "Blue"));
        ArrayList<String> list3 = new ArrayList<>(List.of("Red", "Blue", "Black"));
        
        System.out.println("list1 equals list2? " + list1.equals(list2));   // same items, same order
        System.out.println("list1 equals list3? " + list1.equals(list3));
        
        // Which items of list1 are also in list3?
        for (String c : list1) {
            System.out.println(c + (list3.contains(c) ? " -> in both" : " -> only in list1"));
        }
    }
}
