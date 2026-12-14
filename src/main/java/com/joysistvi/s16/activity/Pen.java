
package com.joysistvi.s16.activity;

public abstract class Pen {

    private String brand;
    private String color;
    private double weightInGrams;

    public Pen(String brand, String color, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.weightInGrams = weightInGrams;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    // Abstract method
    public abstract void write();

    // Overloaded write methods
    public void write(String text) {
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    public void write(String text, String inkColor) {
        System.out.println("Writing \"" + text + "\" in " + inkColor + " ink with a pen.");
    }

    public abstract void prepareToWrite();

    // Regular method
    public void store() {
        System.out.println("Storing the pen in the pencil case.");
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
                "\nColor: " + color +
                "\nWeight in Grams: " + weightInGrams;
    }
}
