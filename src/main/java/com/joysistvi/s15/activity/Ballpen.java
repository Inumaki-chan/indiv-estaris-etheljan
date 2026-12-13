
package com.joysistvi.s15.activity;

public class Ballpen extends Pen {

    private double pointSize;

    public Ballpen(String brand, String color, double weight, double pointSize) {
        super(brand, color, weight);
        this.pointSize = pointSize;
    }

    @Override
    public void write() {
        System.out.println("Writing smoothly with a ballpen.");
    }

    @Override
    public void refill() {
        System.out.println("Replacing the ballpen ink refill.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Clicking the ballpen to extend the tip.");
    }

    @Override
    public String toString() {
        return "Type: Ballpen\n" + super.toString() +
                "\nPoint Size: " + pointSize;
    }
}
