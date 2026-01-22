package com.enigmacamp.task_interface;

public abstract class Shape implements Drawable{
//    Field: name, color
//    Method abstract: calculateArea() - Hitung luas
//    Method abstract: draw() - Gambar shape
//    Method concrete: getInfo() - Info shape

    public String name;
    public String color;

    public Shape(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public Shape() {
    }

    public abstract void calculateArea();
    public abstract void draw();
    public void getInfo(String name, String color){
        System.out.println("nama :" + name + " color :" + color);
    }
}
