package com.shravani.inheritance;

// Q8: Shape with getPerimeter() and getArea(); Circle overrides both
public class ShapeCircleDemo {

    static class Shape {
        double getPerimeter() { return 0; }
        double getArea() { return 0; }
    }

    static class Circle extends Shape {
        double radius;

        Circle(double radius) { this.radius = radius; }

        @Override
        double getPerimeter() { return 2 * Math.PI * radius; }

        @Override
        double getArea() { return Math.PI * radius * radius; }
    }

    public static void main(String[] args) {
        Shape s = new Circle(7);
        System.out.printf("Perimeter of the circle: %.2f%n", s.getPerimeter());
        System.out.printf("Area of the circle: %.2f%n", s.getArea());
    }
}
