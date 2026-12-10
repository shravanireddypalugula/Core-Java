package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q1: Add elements to a hash set
public class AddElements {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        boolean added = set.add("Red");   // duplicate - not added
        System.out.println("HashSet: " + set);
        System.out.println("Adding Red again worked? " + added + " (a set never holds duplicates)");
        // Note: a HashSet has no "end" - it does not keep any order.
    }
}
