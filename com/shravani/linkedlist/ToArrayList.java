package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q23: Convert a linked list to an ArrayList
public class ToArrayList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        ArrayList<String> arrayList = new ArrayList<>(list);   // pass the linked list to the constructor
        System.out.println("LinkedList: " + list);
        System.out.println("ArrayList:  " + arrayList);
        System.out.println("Type now: " + arrayList.getClass().getSimpleName());
    }
}
