package com.shravani.interfaces;

import java.util.Arrays;

// Q11: Sortable interface with sort(int[] array) for DESCENDING order;
//      QuickSort and MergeSort implement it
public class SortableDescendingDemo {

    interface Sortable {
        void sort(int[] array);
    }

    static class QuickSort implements Sortable {
        public void sort(int[] array) {
            quickSort(array, 0, array.length - 1);
        }

        private void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int p = partition(arr, low, high);
                quickSort(arr, low, p - 1);
                quickSort(arr, p + 1, high);
            }
        }

        // Puts the pivot in its final place: bigger values to its left (for descending order)
        private int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (arr[j] > pivot) {
                    i++;
                    int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
                }
            }
            int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
            return i + 1;
        }
    }

    static class MergeSort implements Sortable {
        public void sort(int[] array) {
            if (array.length < 2) return;
            int mid = array.length / 2;
            int[] left = Arrays.copyOfRange(array, 0, mid);
            int[] right = Arrays.copyOfRange(array, mid, array.length);
            sort(left);     // sort each half
            sort(right);
            merge(array, left, right);
        }

        // Combine two sorted halves, always taking the bigger value first (descending)
        private void merge(int[] result, int[] left, int[] right) {
            int i = 0, j = 0, k = 0;
            while (i < left.length && j < right.length) {
                if (left[i] >= right[j]) result[k++] = left[i++];
                else result[k++] = right[j++];
            }
            while (i < left.length) result[k++] = left[i++];
            while (j < right.length) result[k++] = right[j++];
        }
    }

    public static void main(String[] args) {
        int[] a = {34, 7, 23, 32, 5, 62};
        int[] b = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Before Quick Sort: " + Arrays.toString(a));
        new QuickSort().sort(a);
        System.out.println("After Quick Sort (descending): " + Arrays.toString(a));

        System.out.println("Before Merge Sort: " + Arrays.toString(b));
        new MergeSort().sort(b);
        System.out.println("After Merge Sort (descending): " + Arrays.toString(b));
    }
}
