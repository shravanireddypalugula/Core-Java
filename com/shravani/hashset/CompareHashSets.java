package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q10: Compare two hash sets
public class CompareHashSets {
    public static void main(String[] args) {
        HashSet<String> set1 = new HashSet<>(List.of("Red", "Green", "Blue"));
        HashSet<String> set2 = new HashSet<>(List.of("Blue", "Red", "Green"));
        HashSet<String> set3 = new HashSet<>(List.of("Red", "Pink"));
        // Order does not matter for sets - only which elements they contain
        System.out.println("set1 equals set2? " + set1.equals(set2));
        System.out.println("set1 equals set3? " + set1.equals(set3));
        for (String c : set1) {
            System.out.println(c + (set3.contains(c) ? " -> also in set3" : " -> not in set3"));
        }
    }
}
