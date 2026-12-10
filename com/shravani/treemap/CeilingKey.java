package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q26: Least key >= given key (null if none)
public class CeilingKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("ceilingKey(25): " + map.ceilingKey(25));
        System.out.println("ceilingKey(50): " + map.ceilingKey(50));
        System.out.println("ceilingKey(60): " + map.ceilingKey(60));
    }
}
