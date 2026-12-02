package com.shravani.polymorphism;

// Q12: Shape with draw() and calculateArea(); Circle and Cylinder override draw(),
//      and Cylinder overrides calculateArea() to return its total surface area
public class CircleCylinderDemo {

    static class Shape {
        void draw() { System.out.println("Drawing a shape"); }
        double calculateArea() { return 0; }
    }

    static class Circle extends Shape {
        protected double radius;
        Circle(double radius) { this.radius = radius; }

        @Override void draw() { System.out.println("Drawing a circle with radius " + radius); }
        @Override double calculateArea() { return Math.PI * radius * radius; }
    }

    static class Cylinder extends Circle {
        private double height;
        Cylinder(double radius, double height) {
            super(radius);
            this.height = height;
        }

        @Override void draw() {
            System.out.println("Drawing a cylinder with radius " + radius + " and height " + height);
        }

        // Total surface area = 2 x (area of the circle ends) + curved side area
        @Override double calculateArea() {
            return 2 * super.calculateArea() + 2 * Math.PI * radius * height;
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(5), new Cylinder(5, 10)};
        for (Shape s : shapes) {
            s.draw();
            System.out.printf("Area: %.2f%n", s.calculateArea());
        }
    }
}
