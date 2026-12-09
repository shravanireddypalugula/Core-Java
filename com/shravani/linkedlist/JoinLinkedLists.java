package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q17: Join two linked lists
public class JoinLinkedLists {
    public static void main(String[] args) {
        LinkedList<String> list1 = new LinkedList<>(List.of("Red", "Green"));
        LinkedList<String> list2 = new LinkedList<>(List.of("Blue", "Yellow"));
        LinkedList<String> joined = new LinkedList<>(list1);
        joined.addAll(list2);
        System.out.println("list1: " + list1);
        System.out.println("list2: " + list2);
        System.out.println("Joined: " + joined);
    }
}
