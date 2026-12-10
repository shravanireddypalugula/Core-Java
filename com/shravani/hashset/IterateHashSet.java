package com.shravani.hashset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q2: Iterate through all elements in a hash set
public class IterateHashSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        System.out.println("HashSet: " + set);
        for (String c : set) {
            System.out.println("  " + c);
        }
        Iterator<String> it = set.iterator();
        System.out.print("Using an iterator: ");
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();
    }
}
