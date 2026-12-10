package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q2: Count the key-value mappings in a map
public class MapSize {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        System.out.println("Map: " + map);
        System.out.println("Number of mappings (size): " + map.size());
    }
}
