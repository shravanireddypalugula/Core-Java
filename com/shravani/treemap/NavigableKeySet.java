package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q18: NavigableSet view of the keys
public class NavigableKeySet {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        NavigableSet<Integer> keys = map.navigableKeySet();
        System.out.println("Navigable key set: " + keys);
        System.out.println("Keys after 20: " + keys.tailSet(20, false));
        System.out.println("Keys in reverse: " + keys.descendingSet());
    }
}
