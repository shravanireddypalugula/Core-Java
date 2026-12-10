package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q7: Test whether a map has a mapping for a key
public class ContainsKey {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        System.out.println("Map: " + map);
        System.out.println("Contains key 3? " + map.containsKey(3));
        System.out.println("Contains key 9? " + map.containsKey(9));
    }
}
