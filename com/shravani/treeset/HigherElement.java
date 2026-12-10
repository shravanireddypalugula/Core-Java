package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q12: Element strictly greater than a given element
public class HigherElement {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("higher(7): " + nums.higher(7));   // smallest > 7
        System.out.println("higher(4): " + nums.higher(4));
        System.out.println("higher(11): " + nums.higher(11) + " (null = none)");
    }
}
