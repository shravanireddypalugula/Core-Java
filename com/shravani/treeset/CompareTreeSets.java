package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q8: Compare two tree sets
public class CompareTreeSets {
    public static void main(String[] args) {
        TreeSet<String> set1 = new TreeSet<>(List.of("Red", "Green", "Blue"));
        TreeSet<String> set2 = new TreeSet<>(List.of("Blue", "Red", "Green"));
        TreeSet<String> set3 = new TreeSet<>(List.of("Red", "Black"));
        System.out.println("set1 equals set2? " + set1.equals(set2));
        System.out.println("set1 equals set3? " + set1.equals(set3));
        for (String c : set1) {
            System.out.println(c + (set3.contains(c) ? " -> in set3 too" : " -> not in set3"));
        }
    }
}
