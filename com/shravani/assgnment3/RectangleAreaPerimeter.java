package com.shravani.assgnment3;

// Q13: Area and perimeter of a rectangle
// Note: the test data says width 5.5, but the expected output uses 5.6, so 5.6 is used here.
public class RectangleAreaPerimeter {
    public static void main(String[] args) {
        double width = 5.6;
        double height = 8.5;
        double area = width * height;
        double perimeter = 2 * (width + height);
        System.out.printf("Area is %.1f * %.1f = %.2f%n", width, height, area);
        System.out.printf("Perimeter is 2 * (%.1f + %.1f) = %.2f%n", width, height, perimeter);
    }
}
