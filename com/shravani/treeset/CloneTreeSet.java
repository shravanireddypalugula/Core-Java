package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q6: Clone a tree set
public class CloneTreeSet {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("TreeSet (sorted): " + set);
        @SuppressWarnings("unchecked")
        TreeSet<String> copy = (TreeSet<String>) set.clone();
        copy.add("Black");
        System.out.println("Original: " + set);
        System.out.println("Clone (after adding Black): " + copy);
    }
}
