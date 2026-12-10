package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q22: Portion of the map between two keys, choosing inclusive or not
public class SubMapRange {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("subMap(20, true, 40, true):   " + map.subMap(20, true, 40, true));     // 20..40
        System.out.println("subMap(20, false, 40, false): " + map.subMap(20, false, 40, false));   // 30 only
    }
}
