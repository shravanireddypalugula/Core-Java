package com.shravani.polymorphism;

// Q8: Shape with draw() and calculateArea(); Circle, Square and Triangle override both
public class ShapeDrawAreaDemo {

    static class Shape {
        void draw() { System.out.println("Drawing a shape"); }
        double calculateArea() { return 0; }
    }

    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        @Override void draw() { System.out.println("Drawing a circle with radius " + r); }
        @Override double calculateArea() { return Math.PI * r * r; }
    }

    static class Square extends Shape {
        double side;
        Square(double side) { this.side = side; }
        @Override void draw() {
            System.out.println("Drawing a square with side " + side);
            System.out.println("* * * *");
            System.out.println("*     *");
            System.out.println("* * * *");
        }
        @Override double calculateArea() { return side * side; }
    }

    static class Triangle extends Shape {
        double base, height;
        Triangle(double base, double height) { this.base = base; this.height = height; }
        @Override void draw() {
            System.out.println("Drawing a triangle with base " + base + " and height " + height);
            System.out.println("   *");
            System.out.println("  * *");
            System.out.println(" *****");
        }
        @Override double calculateArea() { return 0.5 * base * height; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(3), new Square(4), new Triangle(6, 4)};
        for (Shape s : shapes) {
            s.draw();
            System.out.printf("Area: %.2f%n%n", s.calculateArea());
        }
    }
}
