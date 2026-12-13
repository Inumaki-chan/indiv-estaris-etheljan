
package com.joysistvi.s15.activity;

public class Main {

    public static void main(String[] args) {

        // Runtime Polymorphism
        Pen pen = new Pen("Generic", "Blue", 18.0);
        Pen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Pen marker = new Marker("Pentel", "Red", 35.0, true);
        Pen pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("=== Pen ===");
        testPen(pen);

        System.out.println("\n=== Ballpen ===");
        testPen(ballpen);

        System.out.println("\n=== Marker ===");
        testPen(marker);

        System.out.println("\n=== Pencil ===");
        testPen(pencil);

        // Method Overloading
        System.out.println("\n=== Overloading ===");

        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);

        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.refill();
        pen.prepareToWrite();
    }
}
