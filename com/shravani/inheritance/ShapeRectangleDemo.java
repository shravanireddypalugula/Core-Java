package com.shravani.inheritance;

// Q3: Shape class with getArea(); Rectangle subclass overrides it
public class ShapeRectangleDemo {

    static class Shape {
        double getArea() {
            return 0;
        }
    }

    static class Rectangle extends Shape {
        double length, width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double getArea() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        Shape s = new Rectangle(7, 4);
        System.out.println("Area of the rectangle: " + s.getArea());
    }
}
