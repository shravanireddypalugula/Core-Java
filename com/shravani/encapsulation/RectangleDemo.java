package com.shravani.encapsulation;

// Q3: Rectangle with private length and width, plus public getters and setters
public class RectangleDemo {

    static class Rectangle {
        private double length;
        private double width;

        public double getLength() { return length; }
        public void setLength(double length) {
            if (length > 0) this.length = length;
            else System.out.println("Length must be positive");
        }

        public double getWidth() { return width; }
        public void setWidth(double width) {
            if (width > 0) this.width = width;
            else System.out.println("Width must be positive");
        }
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.setLength(12);
        r.setWidth(5);
        System.out.println("Length: " + r.getLength() + ", Width: " + r.getWidth());

        r.setWidth(0);                 // rejected
        r.setLength(15);
        System.out.println("Length: " + r.getLength() + ", Width: " + r.getWidth());
    }
}
