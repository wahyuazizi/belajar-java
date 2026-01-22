package com.enigmacamp.inheritance;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(10.5, 5.0);
        double rectangleArea = rectangle.getArea();
        double rectanglePerimeter = rectangle.getPerimeter();
        System.out.println("Area of rectangle is: " + rectangleArea);
        System.out.println("Area of rectangle perimeter is: " + rectanglePerimeter);

        Block block = new Block();
        double blockArea = block.getArea();
        double blockPerimeter = block.getPerimeter();
        double blockVolume = block.getVolume();
        System.out.println("Volume of block is: " + blockVolume);
        System.out.println("block perimeter is: " + blockPerimeter);
        System.out.println("block area is: " + blockArea);
    }
}
