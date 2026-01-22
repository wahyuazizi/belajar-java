package com.enigmacamp.static_keyword;

public class Main {
    public static void main(String[] args) {
        Car terios = new Car();
        terios.color = "Merah";
        terios.isEngineOn = false;
        terios.fuel = 100;
//        terios.brand = "Suzuki";

//        System.out.println(terios.color);
//        System.out.println(terios.isEngineOn);
//        System.out.println(terios.fuel);
//        System.out.println(terios.brand);

//        System.out.println("sebelum memanggil engineStart: " + terios.isEngineOn);
//
//        terios.engineStart();
//
//        System.out.println("Setelah memanggil engineStart: " + terios.isEngineOn);

//        Car ayla =  new Car();
//
//        System.out.println("Terios brand: " + terios.brand);
//        System.out.println("Ayla brand: " + ayla.brand);
//
////        Reassign brand
//        terios.brand = "Honda";
//
//        System.out.println("terios brand setelah reassign: " + terios.brand);
//        System.out.println("Ayla brand setelah reassign: " + ayla.brand);
//
////        Panggil method static tanpa membuat objek
//        System.out.println("Car brand: " + Car.getBrand());
//
////        reassign brand
//        Car.brand = "Honda";
//
////        akses brand setelah reassign
//        System.out.println("Car brand after reassign: " + Car.getBrand());
        Car.Engine engine = new Car.Engine();

        engine.showEngineType();

    }
}
