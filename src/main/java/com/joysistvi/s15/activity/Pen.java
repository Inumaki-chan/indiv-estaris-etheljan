
package com.joysistvi.s15.activity;

public class Pen {
    private String brand;
    private String color;
    private double weight;

    public Pen(String brand, String color, double weight) {
        this.brand = brand;
        this.color = color;
        this.weight = weight;
    }

    public void write() {
        System.out.println("Writing with a pen.");
    }

    public void refill() {
        System.out.println("Refilling the pen.");
    }

    public void prepareToWrite() {
        System.out.println("Preparing the pen to write.");
    }

    // Method Overloading
    public void write(String text) {
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    public void write(String text, String inkColor) {
        System.out.println("Writing \"" + text + "\" in " + inkColor + " ink with a pen.");
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
                "\nColor: " + color +
                "\nWeight in Grams: " + weight;
    }
}
