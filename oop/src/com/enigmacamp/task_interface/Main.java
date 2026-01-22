package com.enigmacamp.task_interface;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle("lingkaran", "biru", 3.14, 12);
        Rectangle rectangle = new Rectangle("rectangle", "kuning", 12,6);
        Triangle triangle = new Triangle("segitiga", "merah", 8, 18);

        circle.getInfo("lingkaran", "biru");
        circle.draw();
        circle.calculateArea();
        System.out.println("===".repeat(10));
        rectangle.getInfo("rectangle", "kuning");
        rectangle.draw();
        rectangle.calculateArea();
        System.out.println("===".repeat(10));
        triangle.getInfo("segitiga", "merah");
        triangle.draw();
        triangle.calculateArea();

    }

}
