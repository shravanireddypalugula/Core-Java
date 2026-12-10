package com.shravani.treeset;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q9: Numbers less than 7
public class LessThanSeven {
    public static void main(String[] args) {
        TreeSet<Integer> nums = new TreeSet<>(List.of(1, 3, 5, 7, 9, 11, 2, 8));
        System.out.println("TreeSet: " + nums);
        System.out.println("Numbers less than 7 (headSet(7)): " + nums.headSet(7));
    }
}
