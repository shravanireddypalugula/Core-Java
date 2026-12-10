package com.shravani.treemap;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q12: Greatest key <= given key
public class FloorKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(30, "Blue");
        map.put(10, "Red");
        map.put(50, "White");
        map.put(20, "Green");
        map.put(40, "Yellow");
        System.out.println("TreeMap (always sorted by key): " + map);
        System.out.println("floorKey(35): " + map.floorKey(35));
        System.out.println("floorKey(10): " + map.floorKey(10));
        System.out.println("floorKey(5): " + map.floorKey(5));
    }
}
