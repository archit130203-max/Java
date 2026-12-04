
package com.company;

public class shape_calculation {

    interface Drawable {
        void draw();
    }

    abstract static class Shape {
        abstract double calculateArea();

        void display() {
            System.out.println("Area: " + calculateArea());
        }
    }

    static class Circle extends Shape implements Drawable {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double calculateArea() {
            return 3.14 * radius * radius;
        }

        public void draw() {
            System.out.println("Drawing Circle");
        }
    }

    static class Rectangle extends Shape implements Drawable {
        double length, width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double calculateArea() {
            return length * width;
        }

        public void draw() {
            System.out.println("Drawing Rectangle");
        }
    }

    public static void main(String[] args) {

        Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);

        System.out.println("--- Circle ---");
        c.draw();
        c.display();

        System.out.println("\n--- Rectangle ---");
        r.draw();
        r.display();
    }
}
