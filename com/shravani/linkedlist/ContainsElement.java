package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q22: Check whether an element exists
public class ContainsElement {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue", "Yellow", "White"));
        System.out.println("List: " + list);
        System.out.println("Contains Blue? " + list.contains("Blue"));
        System.out.println("Contains Purple? " + list.contains("Purple"));
    }
}
