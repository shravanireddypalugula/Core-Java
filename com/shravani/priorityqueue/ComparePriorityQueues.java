package com.shravani.priorityqueue;

import java.util.*;   // ArrayList, HashMap, TreeMap, HashSet, TreeSet, PriorityQueue, ...

// Q7: Compare two priority queues
public class ComparePriorityQueues {
    public static void main(String[] args) {
        PriorityQueue<String> queue1 = new PriorityQueue<>(List.of("Red", "Green", "Blue"));
        PriorityQueue<String> queue2 = new PriorityQueue<>(List.of("Red", "Pink", "Blue"));
        // A PriorityQueue has no equals() for its contents, so check each element
        for (String c : queue1) {
            System.out.println(c + (queue2.contains(c) ? " -> in both" : " -> only in queue1"));
        }
        // To compare contents fully, compare them as sorted lists
        List<String> list1 = new ArrayList<>(queue1);
        List<String> list2 = new ArrayList<>(queue2);
        Collections.sort(list1);
        Collections.sort(list2);
        System.out.println("Same elements? " + list1.equals(list2));
    }
}
