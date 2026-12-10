package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q11: Keep only the elements that are in both sets
public class RetainCommon {
    public static void main(String[] args) {
        HashSet<String> set1 = new HashSet<>(List.of("Red", "Green", "Blue", "Yellow"));
        HashSet<String> set2 = new HashSet<>(List.of("Blue", "Yellow", "Pink"));
        System.out.println("set1: " + set1);
        System.out.println("set2: " + set2);
        set1.retainAll(set2);    // removes from set1 everything that is not in set2
        System.out.println("Common elements (set1.retainAll(set2)): " + set1);
    }
}
