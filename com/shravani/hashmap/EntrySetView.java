package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q9: Create a set view of the mappings (entrySet)
public class EntrySetView {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        System.out.println("Entry set: " + entries);
        for (Map.Entry<Integer, String> e : entries) {
            System.out.println("  " + e.getKey() + " = " + e.getValue());
        }
    }
}
