package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q14: Portion with keys less than (or equal to) a key
public class HeadMapInclusive {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("headMap(30, false): " + map.headMap(30, false));   // keys < 30
        System.out.println("headMap(30, true):  " + map.headMap(30, true));    // keys <= 30
    }
}
