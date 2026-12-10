package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q3: Add all elements of one tree set to another
public class AddAll {
    public static void main(String[] args) {
        TreeSet<String> set1 = new TreeSet<>(List.of("Red", "Green"));
        TreeSet<String> set2 = new TreeSet<>(List.of("Blue", "White", "Red"));
        set1.addAll(set2);   // duplicates (Red) are ignored
        System.out.println("After set1.addAll(set2): " + set1);
    }
}
