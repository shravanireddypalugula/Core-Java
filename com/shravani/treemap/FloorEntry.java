package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q11: Mapping for the greatest key <= given key
public class FloorEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("floorEntry(35): " + map.floorEntry(35));   // 30 is the biggest key <= 35
        System.out.println("floorEntry(40): " + map.floorEntry(40));   // exact match counts
        System.out.println("floorEntry(5): " + map.floorEntry(5));     // none -> null
    }
}
