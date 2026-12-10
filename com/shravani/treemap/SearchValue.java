package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q4: Search for a value
public class SearchValue {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("Contains value Green? " + map.containsValue("Green"));
        System.out.println("Contains value Pink? " + map.containsValue("Pink"));
    }
}
