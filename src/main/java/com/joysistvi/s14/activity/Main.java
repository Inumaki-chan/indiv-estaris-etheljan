
package com.joysistvi.s14.activity;

public class Main {

    public static void main(String[] args) {

        // Create Ballpen Object
        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);

        // Create Marker Object
        Marker marker = new Marker("Pentel", "Red", 35.0, true);

        // Create Pencil Object
        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        // Display Ballpen
        System.out.println("=== Ballpen ===");
        System.out.println(ballpen);
        ballpen.write();

        System.out.println();

        // Display Marker
        System.out.println("=== Marker ===");
        System.out.println(marker);
        marker.write();

        System.out.println();

        // Display Pencil
        System.out.println("=== Pencil ===");
        System.out.println(pencil);
        pencil.write();
    }
}
