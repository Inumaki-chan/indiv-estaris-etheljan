
package com.joysistvi.s15.activity;

public class Pencil extends Pen {

    private String hardness;

    public Pencil(String brand, String color, double weight, String hardness) {
        super(brand, color, weight);
        this.hardness = hardness;
    }

    @Override
    public void write() {
        System.out.println("Writing with a pencil.");
    }

    @Override
    public void refill() {
        System.out.println("Replacing the pencil lead.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Sharpening the pencil.");
    }

    @Override
    public String toString() {
        return "Type: Pencil\n" + super.toString() +
                "\nHardness: " + hardness;
    }
}
