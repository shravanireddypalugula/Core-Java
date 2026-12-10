package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q11: Get a set view of the keys (keySet)
public class KeySetView {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        Set<Integer> keys = map.keySet();
        System.out.println("Keys: " + keys);
    }
}
