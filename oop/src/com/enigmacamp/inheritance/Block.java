package com.enigmacamp.inheritance;

//public class Block {
//    double width;
//    double length;
//    double height;
//
//    public Block() {
//    }
//    public Block(double width, double length, double height) {
//        this.width = width;
//        this.length = length;
//        this.height = height;
//    }
//
//    public double getArea(){
//        return 2 * (
//                (length * width) + (length * height) + (width * height)
//                );
//    }
//    public double getPerimeter(){
//        return 4*(length + width + height);
//    }
//
//    public double getVolume(){
//        return length * width * height;
//    }
//}

public class Block extends Rectangle{
    double height;


    public Block(){

    }

    public Block(double height, double width, double length){
        super(height,width);
        this.height = height;
    }

    public double getArea(){
        return 2 * ((length * width) + (length * height) + (width * height));
    }

    public double getPerimeter(){
        return 4*(length + width + height);
    }

    public double getVolume(){
        return length * width * height;
    }
}
