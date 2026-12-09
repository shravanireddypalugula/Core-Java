package com.shravani.linkedlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Q6: Insert elements at the first and last position
public class InsertFirstAndLast {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(List.of("Red", "Green", "Blue"));
        System.out.println("Before: " + list);
        list.addFirst("Black");
        list.addLast("White");
        System.out.println("After addFirst(Black) and addLast(White): " + list);
    }
}
