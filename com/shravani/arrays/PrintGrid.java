package com.shravani.arrays;

// Q3: Print a 10 x 10 grid of dashes
public class PrintGrid {
    public static void main(String[] args) {
        char[][] grid = new char[10][10];
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                grid[row][col] = '-';
                System.out.print(grid[row][col] + " ");
            }
            System.out.println();
        }
    }
}
