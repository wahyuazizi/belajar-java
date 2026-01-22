package com.enigmacamp.task_interface;

public class Rectangle extends Shape{
    protected Integer panjang;
    protected Integer lebar;

    public Rectangle(String name, String color, Integer panjang, Integer lebar) {
        super(name, color);
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public Rectangle(String name, String color) {
        super(name, color);
    }

    public Rectangle() {
    }



    @Override
    public void calculateArea() {
        System.out.println("Luas = "+ panjang * lebar);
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
