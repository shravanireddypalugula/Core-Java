package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q11: Element less than or equal to a given element
public class FloorElement {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("floor(6): " + nums.floor(6));   // biggest <= 6
        System.out.println("floor(7): " + nums.floor(7));
        System.out.println("floor(0): " + nums.floor(0) + " (null = none)");
    }
}
