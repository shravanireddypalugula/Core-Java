package com.shravani.hashmap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q10: Get the value of a key
public class GetValue {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.put(4, "Yellow");
        System.out.println("Map: " + map);
        System.out.println("Value for key 2: " + map.get(2));
        System.out.println("Value for key 9: " + map.get(9) + " (null = no such key)");
        System.out.println("getOrDefault(9, \"None\"): " + map.getOrDefault(9, "None"));
    }
}
