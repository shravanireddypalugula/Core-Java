package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q16: Mapping for the greatest key strictly less than a key (null if none)
public class LowerEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("lowerEntry(30): " + map.lowerEntry(30));
        System.out.println("lowerEntry(10): " + map.lowerEntry(10));
    }
}
