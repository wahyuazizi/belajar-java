package com.enigmacamp.task_interface;

public class Circle extends Shape{

    protected double nilaiPi;
    protected double jari2;

    public Circle(String name, String color, double nilaiPi, double jari2) {
        super(name, color);
        this.nilaiPi = nilaiPi;
        this.jari2 = jari2;
    }

    public Circle(String name, String color) {
        super(name, color);
    }

    public Circle() {
    }

    @Override
    public void calculateArea() {
        System.out.println("Luas = "+nilaiPi*(jari2*jari2));
    }

    @Override
    public void draw() {
        System.out.println("Gambar Shape "+this.name);
    }

    @Override
    public void getInfo(String name, String color) {
        super.getInfo(name, color);
    }


}
