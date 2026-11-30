package com.shravani.objects;

// Q3: Rectangle class - calculate area and perimeter
public class RectangleDemo {

    static class Rectangle {
        private double width;
        private double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        double getArea() { return width * height; }
        double getPerimeter() { return 2 * (width + height); }
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 8);
        System.out.println("Area: " + r.getArea());
        System.out.println("Perimeter: " + r.getPerimeter());
    }
}
