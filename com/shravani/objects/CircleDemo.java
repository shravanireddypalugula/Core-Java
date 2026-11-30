package com.shravani.objects;

// Q4: Circle class - radius can be read and changed; calculate area and circumference
public class CircleDemo {

    static class Circle {
        private double radius;

        Circle(double radius) { this.radius = radius; }

        public double getRadius() { return radius; }
        public void setRadius(double radius) {
            if (radius > 0) {
                this.radius = radius;
            } else {
                System.out.println("Radius must be positive");
            }
        }

        double getArea() { return Math.PI * radius * radius; }
        double getCircumference() { return 2 * Math.PI * radius; }
    }

    public static void main(String[] args) {
        Circle c = new Circle(5);
        System.out.println("Radius: " + c.getRadius());
        System.out.printf("Area: %.2f%n", c.getArea());
        System.out.printf("Circumference: %.2f%n", c.getCircumference());

        c.setRadius(10);
        System.out.println("\nNew radius: " + c.getRadius());
        System.out.printf("Area: %.2f%n", c.getArea());
        System.out.printf("Circumference: %.2f%n", c.getCircumference());
    }
}
