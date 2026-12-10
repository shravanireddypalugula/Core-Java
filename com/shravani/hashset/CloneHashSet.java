package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q6: Clone a hash set
public class CloneHashSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        @SuppressWarnings("unchecked")
        HashSet<String> copy = (HashSet<String>) set.clone();
        copy.add("White");
        System.out.println("Original: " + set);
        System.out.println("Clone (after adding White): " + copy);
    }
}
