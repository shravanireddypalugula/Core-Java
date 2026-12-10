package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q10: Element greater than or equal to a given element
public class CeilingElement {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("ceiling(6): " + nums.ceiling(6));   // smallest >= 6
        System.out.println("ceiling(7): " + nums.ceiling(7));
        System.out.println("ceiling(20): " + nums.ceiling(20) + " (null = none)");
    }
}
