package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q25: Mapping for the least key >= given key (null if none)
public class CeilingEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("ceilingEntry(25): " + map.ceilingEntry(25));
        System.out.println("ceilingEntry(40): " + map.ceilingEntry(40));
        System.out.println("ceilingEntry(60): " + map.ceilingEntry(60));
    }
}
