package com.enigmacamp.task_interface;

public class Triangle extends Shape{
    protected double alas;
    protected double tinggi;

    public Triangle(String name, String color, double alas, double tinggi) {
        super(name, color);
        this.alas = alas;
        this.tinggi = tinggi;
    }

    public Triangle(String name, String color) {
        super(name, color);
    }

    public Triangle() {
    }

    @Override
    public void calculateArea() {
        System.out.println("Luas = "+ 0.5 * alas * tinggi);
    }

    @Override
    public void draw() {
        System.out.println("Gambar shape "+this.name);
    }

    @Override
    public void getInfo(String name, String color) {
        super.getInfo(name, color);
    }

}
