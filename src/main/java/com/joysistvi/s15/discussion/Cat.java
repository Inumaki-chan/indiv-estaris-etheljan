package com.joysistvi.s15.discussion;

// Child / Sub Class
// IS-A Relationship
// tightly coupled / tight coupling
public class Cat extends Animal {

    private String furColor;

    public Cat(String name, int ageInMonths, String furColor) {
        super(name, ageInMonths);
        this.furColor = furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    public void scratch() {
        System.out.println(getName() + " is scratching the sofa.");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow meow!");
    }

    @Override
    public void eat() {
        super.eat();
        System.out.println(getName() + "specially loves cat food.");
    }


    // Specific method of Cat Class
    public String getFurColor() {
        return furColor;
    }



    @Override
    public String toString() {
        return "Type: Cat\n" +
                super.toString() + "\n" +
                "Fur Color: " + furColor;
    }
}
