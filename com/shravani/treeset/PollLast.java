package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q15: Retrieve and remove the last element
public class PollLast {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("pollLast(): " + nums.pollLast());
        System.out.println("After: " + nums);
    }
}
