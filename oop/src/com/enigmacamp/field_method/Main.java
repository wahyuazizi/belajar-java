package com.enigmacamp.field_method;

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

        System.out.println("sebelum memanggil engineStart: " + terios.isEngineOn);

        terios.engineStart();

        System.out.println("Setelah memanggil engineStart: " + terios.isEngineOn);
    }
}
