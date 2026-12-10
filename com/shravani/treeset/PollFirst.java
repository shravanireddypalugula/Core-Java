package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q14: Retrieve and remove the first element
public class PollFirst {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("pollFirst(): " + nums.pollFirst());
        System.out.println("After: " + nums);
    }
}
