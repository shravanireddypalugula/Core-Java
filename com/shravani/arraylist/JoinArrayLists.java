package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q15: Join two ArrayLists
public class JoinArrayLists {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>(List.of("Red", "Green"));
        ArrayList<String> list2 = new ArrayList<>(List.of("Blue", "Yellow"));
        ArrayList<String> joined = new ArrayList<>(list1);
        joined.addAll(list2);      // adds every element of list2 to the end
        System.out.println("list1: " + list1);
        System.out.println("list2: " + list2);
        System.out.println("Joined: " + joined);
    }
}
