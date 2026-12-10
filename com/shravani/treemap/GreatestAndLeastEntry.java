package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q8: Mappings for the greatest and least keys
public class GreatestAndLeastEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("Least key entry (firstEntry): " + map.firstEntry());
        System.out.println("Greatest key entry (lastEntry): " + map.lastEntry());
    }
}
