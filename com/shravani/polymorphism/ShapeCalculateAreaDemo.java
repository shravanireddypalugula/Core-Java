package com.shravani.polymorphism;

// Q3: Shape with calculateArea(); Circle, Rectangle and Triangle override it
public class ShapeCalculateAreaDemo {

    static class Shape {
        double calculateArea() { return 0; }
    }

    static class Circle extends Shape {
        double radius;
        Circle(double radius) { this.radius = radius; }
        @Override
        double calculateArea() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        double length, width;
        Rectangle(double length, double width) { this.length = length; this.width = width; }
        @Override
        double calculateArea() { return length * width; }
    }

    static class Triangle extends Shape {
        double base, height;
        Triangle(double base, double height) { this.base = base; this.height = height; }
        @Override
        double calculateArea() { return 0.5 * base * height; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(5), new Rectangle(4, 6), new Triangle(8, 5)};
        for (Shape s : shapes) {
            System.out.printf("%s area: %.2f%n", s.getClass().getSimpleName(), s.calculateArea());
        }
    }
}
