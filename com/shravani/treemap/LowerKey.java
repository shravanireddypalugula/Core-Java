package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q17: Greatest key strictly less than a key (null if none)
public class LowerKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("lowerKey(30): " + map.lowerKey(30));
        System.out.println("lowerKey(45): " + map.lowerKey(45));
        System.out.println("lowerKey(10): " + map.lowerKey(10));
    }
}
