package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q21: Retrieve, but do not remove, the last element
public class PeekLast {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("List: " + list);
        System.out.println("peekLast(): " + list.peekLast());
        System.out.println("List is unchanged: " + list);
    }
}
