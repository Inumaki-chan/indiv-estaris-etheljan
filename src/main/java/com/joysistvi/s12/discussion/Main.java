package com.joysistvi.s12.discussion;

public class Main {

    public static void main(String[] args) {
        Laptop laptop = new Laptop(); // Instantiating an object of Laptop class
        laptop.brand = "HP";
        laptop.color ="Gray";
        laptop.cpu = "i5";
        laptop.ramInGb = 8;
        laptop.weightInKg = 1.2f;

        laptop.browse();
        laptop.editVideo();
        laptop.watchMovie();
        laptop.playGames();
        laptop.storeFiles();

        Laptop laptop2 = new Laptop();
        laptop2.brand = "Acer";
        laptop2.color = "White";
        laptop2.weightInKg = 1.5f;
        laptop2.ramInGb = 16;
        laptop2.cpu = "Ryzen 7";

        laptop2.storeFiles();
        laptop2.playGames();
        laptop2.editVideo();

        Laptop laptop3 = new Laptop();
        laptop3.brand = "Lenovo";
        laptop3.color = "Black";
        laptop3.cpu = "i9";
        laptop3.ramInGb = 32;

        laptop3.browse();
        laptop3.editVideo();
        laptop3.playGames();
    }
}
