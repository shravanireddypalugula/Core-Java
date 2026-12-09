package com.shravani.arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Q18: Test whether an ArrayList is empty
public class CheckEmpty {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(List.of("Red", "Green"));
        System.out.println(colors + " is empty? " + colors.isEmpty());
        colors.clear();
        System.out.println(colors + " is empty? " + colors.isEmpty());
    }
}
