package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q15: Least key strictly greater than a key (null if none)
public class HigherKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("higherKey(20): " + map.higherKey(20));
        System.out.println("higherKey(35): " + map.higherKey(35));
        System.out.println("higherKey(50): " + map.higherKey(50));
    }
}
