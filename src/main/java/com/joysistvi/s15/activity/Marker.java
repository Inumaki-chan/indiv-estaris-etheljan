
package com.joysistvi.s15.activity;

public class Marker extends Pen {

    private boolean permanent;

    public Marker(String brand, String color, double weight, boolean permanent) {
        super(brand, color, weight);
        this.permanent = permanent;
    }

    @Override
    public void write() {
        System.out.println("Writing boldly with a marker.");
    }

    @Override
    public void refill() {
        System.out.println("Refilling the marker ink.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Removing the marker cap.");
    }

    @Override
    public String toString() {
        return "Type: Marker\n" + super.toString() +
                "\nPermanent: " + (permanent ? "Yes" : "No");
    }
}
