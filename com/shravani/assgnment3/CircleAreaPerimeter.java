package com.shravani.assgnment3;

// Q11: Area and perimeter of a circle
public class CircleAreaPerimeter {
    public static void main(String[] args) {
        double radius = 7.5;
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);
    }
}
