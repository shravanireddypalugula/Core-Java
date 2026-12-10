package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q16: Remove a given element
public class RemoveElement {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        nums.remove(5);
        System.out.println("After remove(5): " + nums);
    }
}
