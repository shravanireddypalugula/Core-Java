package com.shravani.interfaces;

import java.util.Arrays;

// Q7: Sortable interface with sort() for ascending order; BubbleSort and SelectionSort implement it
public class SortableAscendingDemo {

    interface Sortable {
        void sort(int[] arr);
    }

    static class BubbleSort implements Sortable {
        // Repeatedly swap neighbours that are in the wrong order
        public void sort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }
    }

    static class SelectionSort implements Sortable {
        // Find the smallest remaining element and move it to the front
        public void sort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] < arr[minIndex]) minIndex = j;
                }
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11};
        int[] b = {5, 1, 4, 2, 8};

        System.out.println("Before Bubble Sort: " + Arrays.toString(a));
        new BubbleSort().sort(a);
        System.out.println("After Bubble Sort: " + Arrays.toString(a));

        System.out.println("Before Selection Sort: " + Arrays.toString(b));
        new SelectionSort().sort(b);
        System.out.println("After Selection Sort: " + Arrays.toString(b));
    }
}
