package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q8: Test whether a map has a mapping for a value
public class ContainsValue {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        System.out.println("Map: " + map);
        System.out.println("Contains value Blue? " + map.containsValue("Blue"));
        System.out.println("Contains value Pink? " + map.containsValue("Pink"));
    }
}
