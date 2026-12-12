package com.joysistvi.s14.discussion;

public class Dog extends Animal{

    private String breed;

    public Dog(String name, int ageInMonths, String breed) {
        super(name, ageInMonths);
        this.breed = breed;
    }

    public void swim() {
        System.out.println(getName() + " can swim");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return "Type: Dog\n" +
                super.toString() + "\n" +
                "Breed: " + breed;
    }
}
