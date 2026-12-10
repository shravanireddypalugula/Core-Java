package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q8: Convert a hash set to a tree set
public class ToTreeSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        TreeSet<String> sorted = new TreeSet<>(set);   // TreeSet sorts the elements
        System.out.println("TreeSet (sorted): " + sorted);
    }
}
