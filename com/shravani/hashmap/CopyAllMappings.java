package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q3: Copy all mappings from one map to another
public class CopyAllMappings {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        HashMap<Integer, String> map2 = new HashMap<>();
        map2.put(10, "White");
        System.out.println("map:  " + map);
        System.out.println("map2 before: " + map2);
        map2.putAll(map);         // copies every key-value pair into map2
        System.out.println("map2 after putAll(map): " + map2);
    }
}
