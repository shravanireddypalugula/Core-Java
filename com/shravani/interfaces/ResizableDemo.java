package com.shravani.interfaces;

// Q5: Resizable interface with resizeWidth() and resizeHeight(); Rectangle implements it
public class ResizableDemo {

    interface Resizable {
        void resizeWidth(int width);
        void resizeHeight(int height);
    }

    static class Rectangle implements Resizable {
        private int width, height;

        Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        public void resizeWidth(int width) {
            this.width = width;
            System.out.println("Width resized to " + width);
        }

        public void resizeHeight(int height) {
            this.height = height;
            System.out.println("Height resized to " + height);
        }

        void printSize() {
            System.out.println("Rectangle: " + width + " x " + height);
        }
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        r.printSize();
        r.resizeWidth(20);
        r.resizeHeight(15);
        r.printSize();
    }
}
