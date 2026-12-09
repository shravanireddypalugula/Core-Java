package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q25: Test whether a linked list is empty
public class CheckEmpty {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println(list + " is empty? " + list.isEmpty());
        list.clear();
        System.out.println(list + " is empty? " + list.isEmpty());
    }
}
