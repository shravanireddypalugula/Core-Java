package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q13: Element strictly less than a given element
public class LowerElement {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("lower(7): " + nums.lower(7));   // biggest < 7
        System.out.println("lower(4): " + nums.lower(4));
        System.out.println("lower(1): " + nums.lower(1) + " (null = none)");
    }
}
