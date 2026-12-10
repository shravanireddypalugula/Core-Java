package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q1: Associate a value with a key in a HashMap
public class PutKeyValue {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");        // put(key, value)
        map.put(2, "Green");
        map.put(3, "Blue");
        System.out.println("Map: " + map);
        map.put(2, "Black");      // same key again = the old value is replaced
        System.out.println("After put(2, \"Black\"): " + map);
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println("  Key " + e.getKey() + " -> " + e.getValue());
        }
    }
}
