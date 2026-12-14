
package com.joysistvi.s16.activity;

public class Main {

    // Accepts any object that extends Pen
    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
        System.out.println();
    }

    // Accepts any object that implements Refillable
    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    // Accepts only objects that implement Clickable
    public static void testClickable(Clickable clickable) {
        clickable.click();
    }

    public static void main(String[] args) {

        // An abstract class cannot be instantiated directly.
        // Pen pen = new Pen("Pilot", "Black", 20.0);
        // This produces a compile-time error.

        // Creating objects
        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);

        Marker marker = new Marker("Pentel", "Red", 35.0, true);

        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");


        // Testing Pen (Polymorphism)
        System.out.println("=== testPen(): Ballpen ===");
        testPen(ballpen);

        System.out.println("=== testPen(): Marker ===");
        testPen(marker);

        System.out.println("=== testPen(): Pencil ===");
        testPen(pencil);


        // Testing Refillable interface
        System.out.println("=== testRefillable() ===");

        testRefillable(ballpen);
        testRefillable(marker);
        testRefillable(pencil);


        // Testing Clickable interface
        System.out.println("\n=== testClickable() ===");

        testClickable(ballpen);

        // Marker and Pencil cannot be passed to testClickable()
        // because they do not implement the Clickable interface.


        // Demonstrating method overloading
        System.out.println("\n=== Overloaded write() methods ===");

        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);

        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }
}
