package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q24: Compare two linked lists
public class CompareLinkedLists {
    public static void main(String[] args) {
        LinkedList<String> list1 = new LinkedList<>(List.of("Red", "Green", "Blue"));
        LinkedList<String> list2 = new LinkedList<>(List.of("Red", "Green", "Blue"));
        LinkedList<String> list3 = new LinkedList<>(List.of("Red", "Black", "Blue"));
        System.out.println("list1 equals list2? " + list1.equals(list2));
        System.out.println("list1 equals list3? " + list1.equals(list3));
        for (String c : list1) {
            System.out.println(c + (list3.contains(c) ? " -> in both" : " -> only in list1"));
        }
    }
}
