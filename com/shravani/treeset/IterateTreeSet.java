package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q2: Iterate through all elements
public class IterateTreeSet {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("TreeSet (sorted): " + set);
        for (String c : set) {
            System.out.println("  " + c);
        }
    }
}
